package com.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.course.common.exception.BusinessException;
import com.course.common.result.ResultCode;
import com.course.entity.CourseSession;
import com.course.entity.Enrollment;
import com.course.mapper.CourseSessionMapper;
import com.course.mapper.EnrollmentMapper;
import com.course.service.EnrollmentService;
import com.course.utils.TimeConflictUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentMapper enrollmentMapper;
    private final CourseSessionMapper sessionMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void enroll(Long studentId, Long sessionId) {
        // 1. 查询目标课程
        CourseSession session = sessionMapper.selectById(sessionId);
        if (session == null) {
            throw new BusinessException(ResultCode.SESSION_NOT_EXIST);
        }

        // 2. 是否已选
        Enrollment existing = enrollmentMapper.selectOne(
                new LambdaQueryWrapper<Enrollment>()
                        .eq(Enrollment::getStudentId, studentId)
                        .eq(Enrollment::getSessionId, sessionId)
        );
        if (existing != null && existing.getStatus() == 1) {
            throw new BusinessException(ResultCode.ALREADY_ENROLLED);
        }

        // 3. 是否满员
        if (session.getSelectedCount() >= session.getCapacity()) {
            throw new BusinessException(ResultCode.SESSION_FULL);
        }

        // 4. 时间冲突检测
        List<Enrollment> enrollments = enrollmentMapper.selectList(
                new LambdaQueryWrapper<Enrollment>()
                        .eq(Enrollment::getStudentId, studentId)
                        .eq(Enrollment::getStatus, 1)
        );
        if (!enrollments.isEmpty()) {
            List<Long> sessionIds = enrollments.stream()
                    .map(Enrollment::getSessionId)
                    .collect(Collectors.toList());
            List<CourseSession> enrolledSessions = sessionMapper.selectBatchIds(sessionIds);
            if (TimeConflictUtil.hasConflict(session, enrolledSessions)) {
                throw new BusinessException(ResultCode.TIME_CONFLICT);
            }
        }

        // 5. 保存选课记录（重选或新选）
        if (existing != null) {
            existing.setStatus(1);
            enrollmentMapper.updateById(existing);
        } else {
            Enrollment enrollment = new Enrollment();
            enrollment.setStudentId(studentId);
            enrollment.setSessionId(sessionId);
            enrollment.setStatus(1);
            enrollmentMapper.insert(enrollment);
        }

        // 6. 乐观锁更新已选人数
        int rows = sessionMapper.update(null,
                new com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<CourseSession>()
                        .eq(CourseSession::getId, sessionId)
                        .eq(CourseSession::getVersion, session.getVersion())
                        .setSql("selected_count = selected_count + 1, version = version + 1")
        );
        if (rows == 0) {
            throw new BusinessException("选课失败，请重试");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void drop(Long studentId, Long sessionId) {
        // 1. 查询选课记录
        Enrollment enrollment = enrollmentMapper.selectOne(
                new LambdaQueryWrapper<Enrollment>()
                        .eq(Enrollment::getStudentId, studentId)
                        .eq(Enrollment::getSessionId, sessionId)
                        .eq(Enrollment::getStatus, 1)
        );
        if (enrollment == null) {
            throw new BusinessException(ResultCode.NOT_ENROLLED);
        }

        // 2. 退课（逻辑删除 -> 状态置0）
        enrollment.setStatus(0);
        enrollmentMapper.updateById(enrollment);

        // 3. 更新已选人数 -1
        sessionMapper.update(null,
                new com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper<CourseSession>()
                        .eq(CourseSession::getId, sessionId)
                        .setSql("selected_count = selected_count - 1")
        );
    }
}
