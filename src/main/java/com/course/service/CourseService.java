package com.course.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.course.dto.CourseDTO;
import com.course.entity.Course;
import com.course.vo.CourseDetailVO;
import com.course.vo.CourseVO;

public interface CourseService extends IService<Course> {

    IPage<CourseVO> pageList(int pageNum, int pageSize, String keyword);

    CourseDetailVO detail(Long id);

    void add(CourseDTO dto);

    void update(Long id, CourseDTO dto);
}
