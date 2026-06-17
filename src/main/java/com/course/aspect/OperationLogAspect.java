package com.course.aspect;

import com.course.annotation.Log;
import com.course.entity.OperationLog;
import com.course.mapper.OperationLogMapper;
import com.course.utils.SecurityUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.time.LocalDateTime;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class OperationLogAspect {

    private final OperationLogMapper operationLogMapper;
    private final ObjectMapper objectMapper;

    @Around("@annotation(com.course.annotation.Log)")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object result = null;
        Throwable error = null;

        try {
            result = point.proceed();
        } catch (Throwable e) {
            error = e;
        }

        try {
            saveLog(point, startTime);
        } catch (Exception e) {
            log.error("操作日志保存失败", e);
        }

        if (error != null) throw error;
        return result;
    }

    private void saveLog(ProceedingJoinPoint point, long startTime) {
        MethodSignature signature = (MethodSignature) point.getSignature();
        Method method = signature.getMethod();
        Log logAnnotation = method.getAnnotation(Log.class);

        OperationLog operationLog = new OperationLog();

        // 操作人
        Long userId = SecurityUtil.getCurrentUserId();
        String username = SecurityUtil.getCurrentUsername();
        operationLog.setUserId(userId);
        operationLog.setUsername(username);

        // 操作描述
        operationLog.setOperation(logAnnotation.value());

        // 方法全路径
        operationLog.setMethod(point.getTarget().getClass().getName()
                + "." + method.getName());

        // 请求参数（序列化，最多500字符）
        try {
            String params = objectMapper.writeValueAsString(point.getArgs());
            if (params.length() > 500) {
                params = params.substring(0, 500) + "...";
            }
            operationLog.setParams(params);
        } catch (Exception ignored) {
            operationLog.setParams("序列化失败");
        }

        // IP 地址
        try {
            ServletRequestAttributes attrs =
                    (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attrs != null) {
                HttpServletRequest request = attrs.getRequest();
                operationLog.setIp(getClientIp(request));
            }
        } catch (Exception ignored) {}

        // 耗时
        operationLog.setSpendTime((int) (System.currentTimeMillis() - startTime));

        // 时间
        operationLog.setCreateTime(LocalDateTime.now());

        operationLogMapper.insert(operationLog);
    }

    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("X-Real-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        // 多级代理取第一个
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        return ip;
    }
}
