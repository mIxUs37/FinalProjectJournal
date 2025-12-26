package com.example.journal.controller;

import com.example.journal.dto.request.AnnouncementRequest;
import com.example.journal.dto.response.AnnouncementResponse;
import com.example.journal.service.AnnouncementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
@RestController
@RequestMapping("/api/announcements")
@RequiredArgsConstructor
public class AnnouncementController {

    private final AnnouncementService announcementService;

    @PreAuthorize("isAuthenticated()")
    @PostMapping
    public AnnouncementResponse create(@Valid @RequestBody AnnouncementRequest request) {
        return announcementService.create(request);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public AnnouncementResponse getById(@PathVariable Long id) {
        return announcementService.getById(id);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public List<AnnouncementResponse> getAll() {
        return announcementService.getAll();
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/by-course/{courseId}")
    public List<AnnouncementResponse> getByCourseId(@PathVariable Long courseId) {
        return announcementService.getByCourseId(courseId);
    }

    @PreAuthorize("isAuthenticated()")
    @PutMapping("/{id}")
    public AnnouncementResponse update(@PathVariable Long id, @Valid @RequestBody AnnouncementRequest request) {
        return announcementService.update(id, request);
    }

    @PreAuthorize("isAuthenticated()")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        announcementService.delete(id);
    }
}
