package com.course.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.course.entity.Lesson;

import java.util.List;

public interface LessonService extends IService<Lesson> {

    List<Lesson> listByChapterId(Long chapterId);
}
