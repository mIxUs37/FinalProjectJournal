package com.example.journal.controller;

import com.example.journal.dto.request.ModuleRequest;
import com.example.journal.dto.response.ModuleResponse;
import com.example.journal.service.ModuleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/modules")
@RequiredArgsConstructor
public class ModuleController {

    private final ModuleService moduleService;

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PostMapping
    public ModuleResponse create(@Valid @RequestBody ModuleRequest request) {
        return moduleService.create(request);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public ModuleResponse getById(@PathVariable Long id) {
        return moduleService.getById(id);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public List<ModuleResponse> getAll() {
        return moduleService.getAll();
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/by-course/{courseId}")
    public List<ModuleResponse> getByCourseId(@PathVariable Long courseId) {
        return moduleService.getByCourseId(courseId);
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PutMapping("/{id}")
    public ModuleResponse update(@PathVariable Long id, @Valid @RequestBody ModuleRequest request) {
        return moduleService.update(id, request);
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        moduleService.delete(id);
    }
}
