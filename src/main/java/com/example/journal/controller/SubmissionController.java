package com.example.journal.controller;

import com.example.journal.dto.request.SubmissionRequest;
import com.example.journal.dto.response.SubmissionResponse;
import com.example.journal.service.SubmissionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping
    public SubmissionResponse create(@Valid @RequestBody SubmissionRequest request) {
        return submissionService.create(request);
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping("/{id}")
    public SubmissionResponse getById(@PathVariable Long id) {
        return submissionService.getById(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping
    public List<SubmissionResponse> getAll() {
        return submissionService.getAll();
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping("/by-assignment/{assignmentId}")
    public List<SubmissionResponse> getByAssignmentId(@PathVariable Long assignmentId) {
        return submissionService.getByAssignmentId(assignmentId);
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping("/by-student/{studentId}")
    public List<SubmissionResponse> getByStudentId(@PathVariable Long studentId) {
        return submissionService.getByStudentId(studentId);
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PutMapping("/{id}")
    public SubmissionResponse update(@PathVariable Long id, @Valid @RequestBody SubmissionRequest request) {
        return submissionService.update(id, request);
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        submissionService.delete(id);
    }
}
