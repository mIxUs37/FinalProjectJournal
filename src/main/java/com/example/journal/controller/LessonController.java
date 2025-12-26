package com.example.journal.controller;

import com.example.journal.dto.request.LessonRequest;
import com.example.journal.dto.response.LessonResponse;
import com.example.journal.service.LessonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
public class LessonController {

    private final LessonService lessonService;

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PostMapping
    public LessonResponse create(@Valid @RequestBody LessonRequest request) {
        return lessonService.create(request);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public LessonResponse getById(@PathVariable Long id) {
        return lessonService.getById(id);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public List<LessonResponse> getAll() {
        return lessonService.getAll();
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/by-module/{moduleId}")
    public List<LessonResponse> getByModuleId(@PathVariable Long moduleId) {
        return lessonService.getByModuleId(moduleId);
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PutMapping("/{id}")
    public LessonResponse update(@PathVariable Long id, @Valid @RequestBody LessonRequest request) {
        return lessonService.update(id, request);
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        lessonService.delete(id);
    }
}
