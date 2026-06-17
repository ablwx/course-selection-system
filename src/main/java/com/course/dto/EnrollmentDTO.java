package com.course.dto;

import javax.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EnrollmentDTO {

    @NotNull(message = "开课计划ID不能为空")
    private Long sessionId;
}
