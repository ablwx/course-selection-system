package com.course.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CourseVO {

    private Long id;

    private Long categoryId;

    private String categoryName;

    private String name;

    private String cover;

    private String description;

    private String difficulty;

    private Integer status;

    private LocalDateTime createTime;

    /** 开课计划数量 */
    private Integer sessionCount;
}
