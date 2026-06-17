package com.course.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.course.dto.CourseSessionDTO;
import com.course.entity.CourseSession;

public interface CourseSessionService extends IService<CourseSession> {

    void add(CourseSessionDTO dto);

    void update(Long id, CourseSessionDTO dto);
}
