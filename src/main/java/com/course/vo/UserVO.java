package com.course.vo;

import lombok.Data;

import java.util.List;

@Data
public class UserVO {

    private Long id;

    private String username;

    private String nickname;

    private String phone;

    private String email;

    private String avatar;

    private Integer status;

    private List<String> roles;
}
