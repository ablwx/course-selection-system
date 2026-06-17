package com.course.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.course.common.result.Result;
import com.course.entity.Course;
import com.course.entity.Enrollment;
import com.course.entity.OperationLog;
import com.course.mapper.EnrollmentMapper;
import com.course.mapper.OperationLogMapper;
import com.course.service.CourseService;
import com.course.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "统计接口")
@RestController
@RequestMapping("/statistics")
@RequiredArgsConstructor
public class StatisticsController {

    private final UserService userService;
    private final CourseService courseService;
    private final EnrollmentMapper enrollmentMapper;
    private final OperationLogMapper operationLogMapper;

    @Operation(summary = "平台概览（管理员）")
    @GetMapping("/overview")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Result<OverviewVO> overview() {
        OverviewVO vo = new OverviewVO();
        vo.setUserCount(userService.count());
        vo.setCourseCount(courseService.count(
                new LambdaQueryWrapper<Course>().eq(Course::getStatus, 1)));
        vo.setEnrollmentCount(enrollmentMapper.selectCount(
                new LambdaQueryWrapper<Enrollment>().eq(Enrollment::getStatus, 1)));
        return Result.success(vo);
    }

    @Operation(summary = "操作日志列表（管理员）")
    @GetMapping("/logs")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Result<List<OperationLog>> logs(
            @RequestParam(defaultValue = "20") int limit) {
        List<OperationLog> logs = operationLogMapper.selectList(
                new LambdaQueryWrapper<OperationLog>()
                        .orderByDesc(OperationLog::getCreateTime)
                        .last("LIMIT " + limit)
        );
        return Result.success(logs);
    }

    @Data
    public static class OverviewVO {
        private long userCount;
        private long courseCount;
        private long enrollmentCount;
    }
}
