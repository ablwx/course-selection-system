package com.course.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.course.common.exception.BusinessException;
import com.course.common.result.ResultCode;
import com.course.dto.CourseDTO;
import com.course.entity.Category;
import com.course.entity.Course;
import com.course.entity.CourseSession;
import com.course.mapper.CategoryMapper;
import com.course.mapper.CourseMapper;
import com.course.mapper.CourseSessionMapper;
import com.course.service.CourseService;
import com.course.vo.CourseDetailVO;
import com.course.vo.CourseVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl extends ServiceImpl<CourseMapper, Course> implements CourseService {

    private final CategoryMapper categoryMapper;
    private final CourseSessionMapper courseSessionMapper;

    @Override
    public IPage<CourseVO> pageList(int pageNum, int pageSize, String keyword) {
        Page<Course> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Course> wrapper = new LambdaQueryWrapper<Course>()
                .eq(Course::getStatus, 1)
                .like(StringUtils.hasText(keyword), Course::getName, keyword)
                .orderByDesc(Course::getCreateTime);
        IPage<Course> coursePage = baseMapper.selectPage(page, wrapper);

        return coursePage.convert(course -> {
            CourseVO vo = new CourseVO();
            vo.setId(course.getId());
            vo.setCategoryId(course.getCategoryId());
            vo.setName(course.getName());
            vo.setCover(course.getCover());
            vo.setDescription(course.getDescription());
            vo.setDifficulty(course.getDifficulty());
            vo.setStatus(course.getStatus());
            vo.setCreateTime(course.getCreateTime());

            Category category = categoryMapper.selectById(course.getCategoryId());
            if (category != null) vo.setCategoryName(category.getName());

            Long sessionCount = courseSessionMapper.selectCount(
                    new LambdaQueryWrapper<CourseSession>().eq(CourseSession::getCourseId, course.getId())
            );
            vo.setSessionCount(sessionCount.intValue());
            return vo;
        });
    }

    @Override
    public CourseDetailVO detail(Long id) {
        Course course = baseMapper.selectById(id);
        if (course == null) throw new BusinessException(ResultCode.COURSE_NOT_EXIST);

        CourseDetailVO vo = new CourseDetailVO();
        vo.setId(course.getId());
        vo.setName(course.getName());
        vo.setCover(course.getCover());
        vo.setDescription(course.getDescription());
        vo.setDifficulty(course.getDifficulty());
        vo.setStatus(course.getStatus());
        vo.setCreateTime(course.getCreateTime());

        Category category = categoryMapper.selectById(course.getCategoryId());
        if (category != null) vo.setCategoryName(category.getName());

        List<CourseSession> sessions = courseSessionMapper.selectList(
                new LambdaQueryWrapper<CourseSession>().eq(CourseSession::getCourseId, id)
        );
        vo.setSessions(sessions.stream().map(s -> {
            CourseDetailVO.SessionVO svo = new CourseDetailVO.SessionVO();
            svo.setId(s.getId());
            svo.setSessionName(s.getSessionName());
            svo.setCourseType(s.getCourseType());
            svo.setCapacity(s.getCapacity());
            svo.setSelectedCount(s.getSelectedCount());
            svo.setWeekday(s.getWeekday());
            svo.setStartTime(s.getStartTime());
            svo.setEndTime(s.getEndTime());
            svo.setStartDate(s.getStartDate());
            svo.setEndDate(s.getEndDate());
            return svo;
        }).collect(Collectors.toList()));

        return vo;
    }

    @Override
    public void add(CourseDTO dto) {
        Course course = new Course();
        course.setCategoryId(dto.getCategoryId());
        course.setName(dto.getName());
        course.setCover(dto.getCover());
        course.setDescription(dto.getDescription());
        course.setDifficulty(dto.getDifficulty());
        course.setStatus(dto.getStatus() != null ? dto.getStatus() : 1);
        baseMapper.insert(course);
    }

    @Override
    public void update(Long id, CourseDTO dto) {
        Course course = baseMapper.selectById(id);
        if (course == null) throw new BusinessException(ResultCode.COURSE_NOT_EXIST);

        course.setCategoryId(dto.getCategoryId());
        course.setName(dto.getName());
        course.setCover(dto.getCover());
        course.setDescription(dto.getDescription());
        course.setDifficulty(dto.getDifficulty());
        if (dto.getStatus() != null) course.setStatus(dto.getStatus());
        baseMapper.updateById(course);
    }
}
