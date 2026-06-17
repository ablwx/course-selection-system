package com.course.security;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.course.entity.Permission;
import com.course.entity.Role;
import com.course.entity.RolePermission;
import com.course.entity.User;
import com.course.entity.UserRole;
import com.course.mapper.PermissionMapper;
import com.course.mapper.RoleMapper;
import com.course.mapper.RolePermissionMapper;
import com.course.mapper.UserMapper;
import com.course.mapper.UserRoleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserMapper userMapper;
    private final UserRoleMapper userRoleMapper;
    private final RoleMapper roleMapper;
    private final RolePermissionMapper rolePermissionMapper;
    private final PermissionMapper permissionMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userMapper.selectOne(
                new LambdaQueryWrapper<User>().eq(User::getUsername, username)
        );
        if (user == null) {
            throw new UsernameNotFoundException("用户不存在: " + username);
        }
        List<String> permissions = getPermissions(user.getId());
        return new LoginUser(user, permissions);
    }

    private List<String> getPermissions(Long userId) {
        List<UserRole> userRoles = userRoleMapper.selectList(
                new LambdaQueryWrapper<UserRole>().eq(UserRole::getUserId, userId)
        );
        if (userRoles.isEmpty()) return Collections.emptyList();

        List<Long> roleIds = userRoles.stream().map(UserRole::getRoleId).collect(Collectors.toList());

        // 获取角色名（格式：ROLE_ADMIN）
        List<String> roleNames = roleMapper.selectBatchIds(roleIds)
                .stream().map(Role::getName).collect(Collectors.toList());

        // 获取权限
        List<RolePermission> rolePermissions = rolePermissionMapper.selectList(
                new LambdaQueryWrapper<RolePermission>().in(RolePermission::getRoleId, roleIds)
        );
        if (rolePermissions.isEmpty()) return roleNames;

        List<Long> permIds = rolePermissions.stream().map(RolePermission::getPermissionId).collect(Collectors.toList());
        List<String> permNames = permissionMapper.selectBatchIds(permIds)
                .stream().map(Permission::getName).collect(Collectors.toList());

        // 合并角色名 + 权限名
        roleNames.addAll(permNames);
        return roleNames;
    }
}
