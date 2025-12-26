package com.example.journal.controller;
import com.example.journal.dto.request.GradeRequest;
import com.example.journal.dto.response.GradeResponse;
import com.example.journal.service.GradeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List; @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")

@RestController @RequestMapping("/api/grades")
@RequiredArgsConstructor
public class GradeController {

    private final GradeService gradeService;

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PostMapping
    public GradeResponse create(@Valid @RequestBody GradeRequest request) {
        return gradeService.create(request);
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping("/{id}")
    public GradeResponse getById(@PathVariable Long id) {
        return gradeService.getById(id);
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping("/by-submission/{submissionId}")
    public GradeResponse getBySubmissionId(@PathVariable Long submissionId) {
        return gradeService.getBySubmissionId(submissionId);
    }
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping public List<GradeResponse> getAll() {
        return gradeService.getAll();
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PutMapping("/{id}") public GradeResponse update(@PathVariable Long id, @Valid @RequestBody GradeRequest request) {
        return gradeService.update(id, request);
    }
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id) {
        gradeService.delete(id);
    }
}