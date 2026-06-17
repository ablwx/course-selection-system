package com.course.controller;

import com.course.common.result.Result;
import com.course.entity.Chapter;
import com.course.service.ChapterService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "章节接口")
@RestController
@RequestMapping("/chapters")
@RequiredArgsConstructor
public class ChapterController {

    private final ChapterService chapterService;

    @Operation(summary = "查询课程章节列表")
    @GetMapping("/course/{courseId}")
    public Result<List<Chapter>> listByCourse(@PathVariable Long courseId) {
        return Result.success(chapterService.listByCourseId(courseId));
    }

    @Operation(summary = "新增章节")
    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_TEACHER')")
    public Result<Void> add(@RequestBody Chapter chapter) {
        chapterService.save(chapter);
        return Result.success();
    }

    @Operation(summary = "更新章节")
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_TEACHER')")
    public Result<Void> update(@PathVariable Long id, @RequestBody Chapter chapter) {
        chapter.setId(id);
        chapterService.updateById(chapter);
        return Result.success();
    }

    @Operation(summary = "删除章节")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Result<Void> delete(@PathVariable Long id) {
        chapterService.removeById(id);
        return Result.success();
    }
}
