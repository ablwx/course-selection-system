package com.course.dto;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class CourseSessionDTO {

    @NotNull(message = "课程ID不能为空")
    private Long courseId;

    @NotNull(message = "教师ID不能为空")
    private Long teacherId;

    @NotBlank(message = "开课名称不能为空")
    private String sessionName;

    private String courseType;

    @Min(value = 1, message = "容量至少1人")
    private Integer capacity;

    @NotNull(message = "星期几不能为空")
    private Integer weekday;

    @NotNull(message = "开始时间不能为空")
    private LocalTime startTime;

    @NotNull(message = "结束时间不能为空")
    private LocalTime endTime;

    @NotNull(message = "开课日期不能为空")
    private LocalDate startDate;

    @NotNull(message = "结课日期不能为空")
    private LocalDate endDate;
}
