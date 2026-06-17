package com.course.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.course.entity.Chapter;

import java.util.List;

public interface ChapterService extends IService<Chapter> {

    List<Chapter> listByCourseId(Long courseId);
}
