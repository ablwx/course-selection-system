package com.course.controller;

import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.course.entity.CourseSession;
import com.course.entity.Enrollment;
import com.course.entity.User;
import com.course.mapper.CourseSessionMapper;
import com.course.mapper.EnrollmentMapper;
import com.course.mapper.UserMapper;
import com.course.service.CourseService;
import com.course.vo.EnrollmentExcelVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Tag(name = "导出接口")
@RestController
@RequestMapping("/export")
@RequiredArgsConstructor
public class ExportController {

    private final EnrollmentMapper enrollmentMapper;
    private final UserMapper userMapper;
    private final CourseSessionMapper courseSessionMapper;
    private final CourseService courseService;

    private static final String[] WEEKDAYS = {"", "周一", "周二", "周三", "周四", "周五", "周六", "周日"};
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Operation(summary = "导出选课记录 Excel（管理员）")
    @GetMapping("/enrollments")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public void exportEnrollments(
            @RequestParam(required = false) Long sessionId,
            HttpServletResponse response) throws IOException {

        // 查询选课记录
        LambdaQueryWrapper<Enrollment> wrapper = new LambdaQueryWrapper<Enrollment>()
                .eq(Enrollment::getStatus, 1)
                .eq(sessionId != null, Enrollment::getSessionId, sessionId)
                .orderByDesc(Enrollment::getCreateTime);
        List<Enrollment> enrollments = enrollmentMapper.selectList(wrapper);

        // 组装 VO
        List<EnrollmentExcelVO> voList = new ArrayList<>();
        for (Enrollment e : enrollments) {
            EnrollmentExcelVO vo = new EnrollmentExcelVO();
            vo.setStudentId(e.getStudentId());

            // 学生信息
            User student = userMapper.selectById(e.getStudentId());
            if (student != null) {
                vo.setStudentUsername(student.getUsername());
                vo.setStudentNickname(student.getNickname());
            }

            // 开课计划信息
            CourseSession session = courseSessionMapper.selectById(e.getSessionId());
            if (session != null) {
                vo.setSessionName(session.getSessionName());
                vo.setCourseType("ONLINE".equals(session.getCourseType()) ? "线上" : "线下");
                vo.setWeekday(session.getWeekday() != null && session.getWeekday() <= 7
                        ? WEEKDAYS[session.getWeekday()] : "");
                vo.setTimeRange(session.getStartTime() + " - " + session.getEndTime());

                // 课程名称
                com.course.entity.Course course = courseService.getById(session.getCourseId());
                if (course != null) {
                    vo.setCourseName(course.getName());
                }
            }

            vo.setStatus(e.getStatus() == 1 ? "已选" : "已退");
            vo.setCreateTime(e.getCreateTime() != null ? e.getCreateTime().format(FMT) : "");
            voList.add(vo);
        }

        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("选课记录", "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

        EasyExcel.write(response.getOutputStream(), EnrollmentExcelVO.class)
                .sheet("选课记录")
                .doWrite(voList);
    }
}
