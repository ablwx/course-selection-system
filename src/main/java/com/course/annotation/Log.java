package com.course.annotation;

import java.lang.annotation.*;

/**
 * 操作日志注解，加在 Controller 方法上自动记录日志
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Log {

    /** 操作描述，如"新增课程"、"选课" */
    String value() default "";
}
