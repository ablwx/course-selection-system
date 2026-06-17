package com.course.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.course.entity.Role;
import com.course.mapper.RoleMapper;
import com.course.service.RoleService;
import org.springframework.stereotype.Service;

@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {
}
