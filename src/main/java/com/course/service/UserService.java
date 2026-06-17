package com.course.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.course.dto.LoginDTO;
import com.course.dto.RegisterDTO;
import com.course.entity.User;
import com.course.vo.LoginVO;

public interface UserService extends IService<User> {

    LoginVO login(LoginDTO dto);

    void register(RegisterDTO dto);
}
