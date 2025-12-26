package com.example.journal.controller;

import com.example.journal.dto.request.CalendarEventRequest;
import com.example.journal.dto.response.CalendarEventResponse;
import com.example.journal.service.CalendarEventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/calendar-events")
@RequiredArgsConstructor
public class CalendarEventController {

    private final CalendarEventService calendarEventService;

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PostMapping
    public CalendarEventResponse create(@Valid @RequestBody CalendarEventRequest request) {
        return calendarEventService.create(request);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/{id}")
    public CalendarEventResponse getById(@PathVariable Long id) {
        return calendarEventService.getById(id);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public List<CalendarEventResponse> getAll() {
        return calendarEventService.getAll();
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/by-course/{courseId}")
    public List<CalendarEventResponse> getByCourseId(@PathVariable Long courseId) {
        return calendarEventService.getByCourseId(courseId);
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/by-period")
    public List<CalendarEventResponse> getByPeriod(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to
    ) {
        return calendarEventService.getByPeriod(from, to);
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PutMapping("/{id}")
    public CalendarEventResponse update(@PathVariable Long id, @Valid @RequestBody CalendarEventRequest request) {
        return calendarEventService.update(id, request);
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        calendarEventService.delete(id);
    }
}
