package com.course.utils;

import com.course.security.LoginUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtil {

    public static LoginUser getCurrentLoginUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof LoginUser) {
            return (LoginUser) authentication.getPrincipal();
        }
        return null;
    }

    public static Long getCurrentUserId() {
        LoginUser loginUser = getCurrentLoginUser();
        return loginUser != null ? loginUser.getUser().getId() : null;
    }

    public static String getCurrentUsername() {
        LoginUser loginUser = getCurrentLoginUser();
        return loginUser != null ? loginUser.getUsername() : null;
    }
}
