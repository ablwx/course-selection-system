package com.course.controller;

import com.course.common.result.Result;
import com.course.dto.CourseSessionDTO;
import com.course.service.CourseSessionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "开课计划接口")
@RestController
@RequestMapping("/sessions")
@RequiredArgsConstructor
public class CourseSessionController {

    private final CourseSessionService courseSessionService;

    @Operation(summary = "新增开课计划")
    @PostMapping
    @PreAuthorize("hasAuthority('session:add')")
    public Result<Void> add(@Valid @RequestBody CourseSessionDTO dto) {
        courseSessionService.add(dto);
        return Result.success();
    }

    @Operation(summary = "更新开课计划")
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('session:edit')")
    public Result<Void> update(@PathVariable Long id, @Valid @RequestBody CourseSessionDTO dto) {
        courseSessionService.update(id, dto);
        return Result.success();
    }

    @Operation(summary = "删除开课计划")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('session:edit')")
    public Result<Void> delete(@PathVariable Long id) {
        courseSessionService.removeById(id);
        return Result.success();
    }
}
