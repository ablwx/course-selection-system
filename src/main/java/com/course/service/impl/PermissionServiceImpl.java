package com.course.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.course.entity.Permission;
import com.course.mapper.PermissionMapper;
import com.course.service.PermissionService;
import org.springframework.stereotype.Service;

@Service
public class PermissionServiceImpl extends ServiceImpl<PermissionMapper, Permission> implements PermissionService {
}
