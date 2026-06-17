package com.course.service;

public interface EnrollmentService {

    void enroll(Long studentId, Long sessionId);

    void drop(Long studentId, Long sessionId);
}
