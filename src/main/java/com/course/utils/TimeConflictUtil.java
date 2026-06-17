package com.course.utils;

import com.course.entity.CourseSession;

import java.time.LocalTime;
import java.util.List;

public class TimeConflictUtil {

    /**
     * 检测新选课程是否与已选课程时间冲突
     *
     * @param newSession     新课程
     * @param enrolledSessions 已选的课程列表
     * @return true = 有冲突
     */
    public static boolean hasConflict(CourseSession newSession, List<CourseSession> enrolledSessions) {
        for (CourseSession existing : enrolledSessions) {
            if (isTimeOverlap(newSession, existing)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 判断两个课程是否时间重叠
     * 条件：同一星期几 + 日期范围有交叉 + 时间段有交叉
     */
    private static boolean isTimeOverlap(CourseSession a, CourseSession b) {
        // 不同星期几，不冲突
        if (!a.getWeekday().equals(b.getWeekday())) {
            return false;
        }
        // 日期范围不重叠，不冲突
        if (a.getEndDate().isBefore(b.getStartDate()) || b.getEndDate().isBefore(a.getStartDate())) {
            return false;
        }
        // 时间段是否重叠
        return isTimeRangeOverlap(a.getStartTime(), a.getEndTime(), b.getStartTime(), b.getEndTime());
    }

    private static boolean isTimeRangeOverlap(LocalTime start1, LocalTime end1,
                                               LocalTime start2, LocalTime end2) {
        // 两个时间段不重叠的条件：end1 <= start2 || end2 <= start1
        return !(end1.compareTo(start2) <= 0 || end2.compareTo(start1) <= 0);
    }
}
