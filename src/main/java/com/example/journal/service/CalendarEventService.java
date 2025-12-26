package com.example.journal.service;

import com.example.journal.dto.request.CalendarEventRequest;
import com.example.journal.dto.response.CalendarEventResponse;

import java.time.LocalDateTime;
import java.util.List;

public interface CalendarEventService {
    CalendarEventResponse create(CalendarEventRequest request);
    CalendarEventResponse getById(Long id);
    List<CalendarEventResponse> getAll();
    List<CalendarEventResponse> getByCourseId(Long courseId);
    List<CalendarEventResponse> getByPeriod(LocalDateTime from, LocalDateTime to);
    CalendarEventResponse update(Long id, CalendarEventRequest request);
    void delete(Long id);
}
