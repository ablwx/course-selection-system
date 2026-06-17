package com.course.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

@Data
@ColumnWidth(20)
public class EnrollmentExcelVO {

    @ExcelProperty("学生ID")
    @ColumnWidth(12)
    private Long studentId;

    @ExcelProperty("学生用户名")
    private String studentUsername;

    @ExcelProperty("学生昵称")
    private String studentNickname;

    @ExcelProperty("课程名称")
    @ColumnWidth(25)
    private String courseName;

    @ExcelProperty("开课计划")
    @ColumnWidth(25)
    private String sessionName;

    @ExcelProperty("上课方式")
    @ColumnWidth(12)
    private String courseType;

    @ExcelProperty("星期几")
    @ColumnWidth(10)
    private String weekday;

    @ExcelProperty("上课时间")
    @ColumnWidth(15)
    private String timeRange;

    @ExcelProperty("选课状态")
    @ColumnWidth(12)
    private String status;

    @ExcelProperty("选课时间")
    @ColumnWidth(20)
    private String createTime;
}
