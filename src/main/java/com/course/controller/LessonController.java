package com.course.controller;

import com.course.common.result.Result;
import com.course.entity.Lesson;
import com.course.service.LessonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "课时接口")
@RestController
@RequestMapping("/lessons")
@RequiredArgsConstructor
public class LessonController {

    private final LessonService lessonService;

    @Operation(summary = "查询章节课时列表")
    @GetMapping("/chapter/{chapterId}")
    public Result<List<Lesson>> listByChapter(@PathVariable Long chapterId) {
        return Result.success(lessonService.listByChapterId(chapterId));
    }

    @Operation(summary = "新增课时")
    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_TEACHER')")
    public Result<Void> add(@RequestBody Lesson lesson) {
        lessonService.save(lesson);
        return Result.success();
    }

    @Operation(summary = "更新课时")
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN') or hasRole('ROLE_TEACHER')")
    public Result<Void> update(@PathVariable Long id, @RequestBody Lesson lesson) {
        lesson.setId(id);
        lessonService.updateById(lesson);
        return Result.success();
    }

    @Operation(summary = "删除课时")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public Result<Void> delete(@PathVariable Long id) {
        lessonService.removeById(id);
        return Result.success();
    }
}
