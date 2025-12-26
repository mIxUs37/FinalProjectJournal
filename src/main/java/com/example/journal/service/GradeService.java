package com.example.journal.service;

import com.example.journal.dto.request.GradeRequest;
import com.example.journal.dto.response.GradeResponse;

import java.util.List;

public interface GradeService {
    GradeResponse create(GradeRequest request);
    GradeResponse getById(Long id);
    GradeResponse getBySubmissionId(Long submissionId);
    List<GradeResponse> getAll();
    GradeResponse update(Long id, GradeRequest request);
    void delete(Long id);
}
