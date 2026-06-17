package com.course.controller;

import com.course.common.result.Result;
import com.course.entity.Permission;
import com.course.service.PermissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "权限接口")
@RestController
@RequestMapping("/permissions")
@RequiredArgsConstructor
public class PermissionController {

    private final PermissionService permissionService;

    @Operation(summary = "权限列表")
    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Result<List<Permission>> list() {
        return Result.success(permissionService.list());
    }
}
