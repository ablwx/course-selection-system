package com.course.entity;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.Version;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("course_session")
public class CourseSession extends BaseEntity {

    private Long courseId;

    private Long teacherId;

    private String sessionName;

    /** ONLINE / OFFLINE */
    private String courseType;

    private Integer capacity;

    private Integer selectedCount;

    /** 星期几 1-7 */
    private Integer weekday;

    private LocalTime startTime;

    private LocalTime endTime;

    private LocalDate startDate;

    private LocalDate endDate;

    @Version
    private Integer version;

    @TableLogic
    private Integer deleted;
}
