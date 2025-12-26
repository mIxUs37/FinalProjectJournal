package com.example.journal.controller;

import com.example.journal.dto.request.StudyGroupRequest;
import com.example.journal.dto.response.StudyGroupResponse;
import com.example.journal.service.StudyGroupService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
@RestController
@RequestMapping("/api/groups")
@RequiredArgsConstructor
public class StudyGroupController {

    private final StudyGroupService studyGroupService;

    @PreAuthorize("isAuthenticated()")
    @PostMapping
    public StudyGroupResponse create(@Valid @RequestBody StudyGroupRequest request) {
        return studyGroupService.create(request);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public StudyGroupResponse getById(@PathVariable Long id) {
        return studyGroupService.getById(id);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public List<StudyGroupResponse> getAll() {
        return studyGroupService.getAll();
    }

    @PreAuthorize("isAuthenticated()")
    @PutMapping("/{id}")
    public StudyGroupResponse update(@PathVariable Long id, @Valid @RequestBody StudyGroupRequest request) {
        return studyGroupService.update(id, request);
    }

    @PreAuthorize("isAuthenticated()")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        studyGroupService.delete(id);
    }
}
