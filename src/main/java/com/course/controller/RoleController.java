package com.course.controller;

import com.course.common.result.Result;
import com.course.entity.Role;
import com.course.service.RoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "角色接口")
@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @Operation(summary = "角色列表")
    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Result<List<Role>> list() {
        return Result.success(roleService.list());
    }

    @Operation(summary = "新增角色")
    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Result<Void> add(@RequestBody Role role) {
        roleService.save(role);
        return Result.success();
    }

    @Operation(summary = "删除角色")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Result<Void> delete(@PathVariable Long id) {
        roleService.removeById(id);
        return Result.success();
    }
}
