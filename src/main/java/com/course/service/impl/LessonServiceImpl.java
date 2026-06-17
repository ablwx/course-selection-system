package com.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.course.entity.Lesson;
import com.course.mapper.LessonMapper;
import com.course.service.LessonService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LessonServiceImpl extends ServiceImpl<LessonMapper, Lesson>
        implements LessonService {

    @Override
    public List<Lesson> listByChapterId(Long chapterId) {
        return baseMapper.selectList(
                new LambdaQueryWrapper<Lesson>()
                        .eq(Lesson::getChapterId, chapterId)
                        .orderByAsc(Lesson::getSort)
        );
    }
}
