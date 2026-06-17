package com.course.common.constant;

public class SecurityConstant {

    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String HEADER_TOKEN = "Authorization";
    public static final String REDIS_TOKEN_PREFIX = "token:";

    /**
     * 不需要认证的白名单
     * 注意：antMatchers 匹配的是去掉 context-path 之后的路径
     * 例如实际请求 /api/auth/login，这里只写 /auth/login
     */
    public static final String[] WHITE_LIST = {
            "/auth/login",
            "/auth/register",
            // SpringDoc / Swagger UI (springdoc 1.7.x)
            "/v3/api-docs",
            "/v3/api-docs/**",
            "/swagger-ui/**",
            "/swagger-ui.html",
            "/swagger-resources/**",
            "/webjars/**"
    };
}
