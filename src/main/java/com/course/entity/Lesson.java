package com.course.entity;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("lesson")
public class Lesson extends BaseEntity {

    private Long chapterId;

    private String title;

    private String videoUrl;

    /** 时长（秒） */
    private Integer duration;

    private Integer sort;

    /** 是否免费预览 */
    private Integer isFree;

    @TableLogic
    private Integer deleted;
}
