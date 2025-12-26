package com.example.journal.service;

import com.example.journal.dto.request.SubmissionRequest;
import com.example.journal.dto.response.SubmissionResponse;

import java.util.List;

public interface SubmissionService {
    SubmissionResponse create(SubmissionRequest request);
    SubmissionResponse getById(Long id);
    List<SubmissionResponse> getAll();
    List<SubmissionResponse> getByAssignmentId(Long assignmentId);
    List<SubmissionResponse> getByStudentId(Long studentId);
    SubmissionResponse update(Long id, SubmissionRequest request);
    void delete(Long id);
}
