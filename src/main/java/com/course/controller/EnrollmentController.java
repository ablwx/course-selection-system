package com.course.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.course.annotation.Log;
import com.course.common.result.Result;
import com.course.dto.EnrollmentDTO;
import com.course.entity.CourseSession;
import com.course.entity.Enrollment;
import com.course.mapper.CourseSessionMapper;
import com.course.mapper.EnrollmentMapper;
import com.course.service.CourseService;
import com.course.service.EnrollmentService;
import com.course.utils.SecurityUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@Tag(name = "选课接口")
@RestController
@RequestMapping("/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;
    private final EnrollmentMapper enrollmentMapper;
    private final CourseSessionMapper courseSessionMapper;
    private final CourseService courseService;

    @Operation(summary = "选课")
    @Log("选课")
    @PostMapping
    @PreAuthorize("hasAuthority('enrollment:add')")
    public Result<Void> enroll(@Valid @RequestBody EnrollmentDTO dto) {
        Long studentId = SecurityUtil.getCurrentUserId();
        enrollmentService.enroll(studentId, dto.getSessionId());
        return Result.success();
    }

    @Operation(summary = "退课")
    @Log("退课")
    @DeleteMapping("/{sessionId}")
    @PreAuthorize("hasAuthority('enrollment:drop')")
    public Result<Void> drop(@PathVariable Long sessionId) {
        Long studentId = SecurityUtil.getCurrentUserId();
        enrollmentService.drop(studentId, sessionId);
        return Result.success();
    }

    @Operation(summary = "我的选课列表")
    @GetMapping("/my")
    public Result<List<MyEnrollmentVO>> myEnrollments() {
        Long studentId = SecurityUtil.getCurrentUserId();
        List<Enrollment> list = enrollmentMapper.selectList(
                new LambdaQueryWrapper<Enrollment>()
                        .eq(Enrollment::getStudentId, studentId)
                        .eq(Enrollment::getStatus, 1)
                        .orderByDesc(Enrollment::getCreateTime)
        );

        List<MyEnrollmentVO> result = new ArrayList<>();
        for (Enrollment e : list) {
            CourseSession session = courseSessionMapper.selectById(e.getSessionId());
            if (session == null) continue;
            com.course.entity.Course course = courseService.getById(session.getCourseId());

            MyEnrollmentVO vo = new MyEnrollmentVO();
            vo.setEnrollmentId(e.getId());
            vo.setSessionId(session.getId());
            vo.setSessionName(session.getSessionName());
            vo.setCourseName(course != null ? course.getName() : "");
            vo.setCourseType(session.getCourseType());
            vo.setWeekday(session.getWeekday());
            vo.setStartTime(session.getStartTime() != null ? session.getStartTime().toString() : "");
            vo.setEndTime(session.getEndTime() != null ? session.getEndTime().toString() : "");
            vo.setStartDate(session.getStartDate() != null ? session.getStartDate().toString() : "");
            vo.setEndDate(session.getEndDate() != null ? session.getEndDate().toString() : "");
            result.add(vo);
        }
        return Result.success(result);
    }

    @Data
    public static class MyEnrollmentVO {
        private Long enrollmentId;
        private Long sessionId;
        private String courseName;
        private String sessionName;
        private String courseType;
        private Integer weekday;
        private String startTime;
        private String endTime;
        private String startDate;
        private String endDate;
    }
}
