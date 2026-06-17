package com.course.vo;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Data
public class CourseDetailVO {

    private Long id;
    private String name;
    private String cover;
    private String description;
    private String difficulty;
    private Integer status;
    private String categoryName;
    private LocalDateTime createTime;

    private List<SessionVO> sessions;

    @Data
    public static class SessionVO {
        private Long id;
        private String sessionName;
        private String teacherName;
        private String courseType;
        private Integer capacity;
        private Integer selectedCount;
        private Integer weekday;
        private LocalTime startTime;
        private LocalTime endTime;
        private LocalDate startDate;
        private LocalDate endDate;
    }
}
