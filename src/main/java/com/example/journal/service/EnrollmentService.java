package com.example.journal.service;

import com.example.journal.dto.request.EnrollmentRequest;
import com.example.journal.dto.response.EnrollmentResponse;

import java.util.List;

public interface EnrollmentService {
    EnrollmentResponse create(EnrollmentRequest request);
    EnrollmentResponse getById(Long id);
    List<EnrollmentResponse> getAll();
    List<EnrollmentResponse> getByCourseId(Long courseId);
    List<EnrollmentResponse> getByGroupId(Long groupId);
    List<EnrollmentResponse> getByStudentId(Long studentId);
    EnrollmentResponse update(Long id, EnrollmentRequest request);
    void delete(Long id);
}
