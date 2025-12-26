package com.example.journal.service;

import com.example.journal.dto.request.LessonRequest;
import com.example.journal.dto.response.LessonResponse;

import java.util.List;

public interface LessonService {
    LessonResponse create(LessonRequest request);
    LessonResponse getById(Long id);
    List<LessonResponse> getAll();
    List<LessonResponse> getByModuleId(Long moduleId);
    LessonResponse update(Long id, LessonRequest request);
    void delete(Long id);
}
