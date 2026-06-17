package com.course.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.course.common.exception.BusinessException;
import com.course.common.result.ResultCode;
import com.course.dto.CourseSessionDTO;
import com.course.entity.CourseSession;
import com.course.mapper.CourseSessionMapper;
import com.course.service.CourseSessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseSessionServiceImpl extends ServiceImpl<CourseSessionMapper, CourseSession>
        implements CourseSessionService {

    @Override
    public void add(CourseSessionDTO dto) {
        CourseSession session = new CourseSession();
        mapDtoToEntity(dto, session);
        session.setSelectedCount(0);
        session.setVersion(0);
        baseMapper.insert(session);
    }

    @Override
    public void update(Long id, CourseSessionDTO dto) {
        CourseSession session = baseMapper.selectById(id);
        if (session == null) throw new BusinessException(ResultCode.SESSION_NOT_EXIST);
        mapDtoToEntity(dto, session);
        baseMapper.updateById(session);
    }

    private void mapDtoToEntity(CourseSessionDTO dto, CourseSession session) {
        session.setCourseId(dto.getCourseId());
        session.setTeacherId(dto.getTeacherId());
        session.setSessionName(dto.getSessionName());
        session.setCourseType(dto.getCourseType());
        session.setCapacity(dto.getCapacity());
        session.setWeekday(dto.getWeekday());
        session.setStartTime(dto.getStartTime());
        session.setEndTime(dto.getEndTime());
        session.setStartDate(dto.getStartDate());
        session.setEndDate(dto.getEndDate());
    }
}
