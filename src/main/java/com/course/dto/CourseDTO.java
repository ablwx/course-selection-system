package com.course.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CourseDTO {

    @NotNull(message = "分类不能为空")
    private Long categoryId;

    @NotBlank(message = "课程名称不能为空")
    private String name;

    private String cover;

    private String description;

    private String difficulty;

    private Integer status;
}
