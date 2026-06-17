package com.course.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.course.annotation.Log;
import com.course.common.result.Result;
import com.course.dto.CourseDTO;
import com.course.service.CourseService;
import com.course.vo.CourseDetailVO;
import com.course.vo.CourseVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Tag(name = "课程接口")
@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @Operation(summary = "课程分页列表")
    @GetMapping
    public Result<IPage<CourseVO>> page(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String keyword) {
        return Result.success(courseService.pageList(pageNum, pageSize, keyword));
    }

    @Operation(summary = "课程详情")
    @GetMapping("/{id}")
    public Result<CourseDetailVO> detail(@PathVariable Long id) {
        return Result.success(courseService.detail(id));
    }

    @Operation(summary = "新增课程")
    @Log("新增课程")
    @PostMapping
    @PreAuthorize("hasAuthority('course:add')")
    public Result<Void> add(@Valid @RequestBody CourseDTO dto) {
        courseService.add(dto);
        return Result.success();
    }

    @Operation(summary = "更新课程")
    @Log("更新课程")
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('course:edit')")
    public Result<Void> update(@PathVariable Long id, @Valid @RequestBody CourseDTO dto) {
        courseService.update(id, dto);
        return Result.success();
    }

    @Operation(summary = "删除课程")
    @Log("删除课程")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('course:delete')")
    public Result<Void> delete(@PathVariable Long id) {
        courseService.removeById(id);
        return Result.success();
    }
}
