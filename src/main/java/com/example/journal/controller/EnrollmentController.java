package com.example.journal.controller;

import com.example.journal.dto.request.EnrollmentRequest;
import com.example.journal.dto.response.EnrollmentResponse;
import com.example.journal.service.EnrollmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PreAuthorize("isAuthenticated()")
    @PostMapping
    public EnrollmentResponse create(@Valid @RequestBody EnrollmentRequest request) {
        return enrollmentService.create(request);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public EnrollmentResponse getById(@PathVariable Long id) {
        return enrollmentService.getById(id);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public List<EnrollmentResponse> getAll() {
        return enrollmentService.getAll();
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/by-course/{courseId}")
    public List<EnrollmentResponse> getByCourseId(@PathVariable Long courseId) {
        return enrollmentService.getByCourseId(courseId);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/by-group/{groupId}")
    public List<EnrollmentResponse> getByGroupId(@PathVariable Long groupId) {
        return enrollmentService.getByGroupId(groupId);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/by-student/{studentId}")
    public List<EnrollmentResponse> getByStudentId(@PathVariable Long studentId) {
        return enrollmentService.getByStudentId(studentId);
    }

    @PreAuthorize("isAuthenticated()")
    @PutMapping("/{id}")
    public EnrollmentResponse update(@PathVariable Long id, @Valid @RequestBody EnrollmentRequest request) {
        return enrollmentService.update(id, request);
    }

    @PreAuthorize("isAuthenticated()")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        enrollmentService.delete(id);
    }
}
