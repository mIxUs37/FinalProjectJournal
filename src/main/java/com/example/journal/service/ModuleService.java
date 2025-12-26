package com.example.journal.service;

import com.example.journal.dto.request.ModuleRequest;
import com.example.journal.dto.response.ModuleResponse;

import java.util.List;

public interface ModuleService {
    ModuleResponse create(ModuleRequest request);
    ModuleResponse getById(Long id);
    List<ModuleResponse> getAll();
    List<ModuleResponse> getByCourseId(Long courseId);
    ModuleResponse update(Long id, ModuleRequest request);
    void delete(Long id);
}
