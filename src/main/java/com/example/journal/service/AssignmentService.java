package com.example.journal.service;

import com.example.journal.dto.request.AssignmentRequest;
import com.example.journal.dto.response.AssignmentResponse;

import java.util.List;

public interface AssignmentService {
    AssignmentResponse create(AssignmentRequest request);
    AssignmentResponse getById(Long id);
    List<AssignmentResponse> getAll();
    List<AssignmentResponse> getByLessonId(Long lessonId);
    AssignmentResponse update(Long id, AssignmentRequest request);
    void delete(Long id);
}
