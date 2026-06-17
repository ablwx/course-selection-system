package com.course.entity;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("course")
public class Course extends BaseEntity {

    private Long categoryId;

    private String name;

    private String cover;

    private String description;

    /** BEGINNER / INTERMEDIATE / ADVANCED */
    private String difficulty;

    /** 1上架 0下架 */
    private Integer status;

    @TableLogic
    private Integer deleted;
}
