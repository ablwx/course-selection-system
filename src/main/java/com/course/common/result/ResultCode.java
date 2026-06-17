package com.course.common.result;

import lombok.Getter;

@Getter
public enum ResultCode {

    SUCCESS(200, "操作成功"),
    FAIL(400, "操作失败"),
    UNAUTHORIZED(401, "未登录或Token已过期"),
    FORBIDDEN(403, "无权限访问"),
    NOT_FOUND(404, "资源不存在"),
    INTERNAL_ERROR(500, "服务器内部错误"),

    // 业务码
    USER_NOT_EXIST(1001, "用户不存在"),
    USER_ALREADY_EXIST(1002, "用户名已存在"),
    PASSWORD_ERROR(1003, "用户名或密码错误"),
    USER_DISABLED(1004, "账号已被禁用"),

    COURSE_NOT_EXIST(2001, "课程不存在"),
    SESSION_NOT_EXIST(2002, "开课计划不存在"),
    SESSION_FULL(2003, "该课程已满员"),
    ALREADY_ENROLLED(2004, "您已选过该课程"),
    NOT_ENROLLED(2005, "您未选该课程"),
    TIME_CONFLICT(2006, "与已选课程时间冲突");

    private final Integer code;
    private final String message;

    ResultCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
