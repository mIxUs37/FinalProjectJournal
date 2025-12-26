package com.example.journal.service;

import com.example.journal.dto.request.CourseRequest;
import com.example.journal.dto.response.CourseResponse;

import java.util.List;

public interface CourseService {
    CourseResponse create(CourseRequest request);
    CourseResponse getById(Long id);
    List<CourseResponse> getAll();
    CourseResponse update(Long id, CourseRequest request);
    void delete(Long id);
}
