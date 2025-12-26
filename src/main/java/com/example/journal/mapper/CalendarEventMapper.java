package com.example.journal.mapper;

import com.example.journal.dto.request.CalendarEventRequest;
import com.example.journal.dto.response.CalendarEventResponse;
import com.example.journal.entity.CalendarEvent;
import org.springframework.stereotype.Component;

@Component
public class CalendarEventMapper {

    public CalendarEvent toEntity(CalendarEventRequest request) {
        CalendarEvent e = new CalendarEvent();
        e.setCourseId(request.getCourseId());
        e.setTitle(request.getTitle());
        e.setDescription(request.getDescription());
        e.setEventType(request.getEventType());
        e.setStartAt(request.getStartAt());
        e.setEndAt(request.getEndAt());
        e.setCreatedBy(request.getCreatedBy());
        return e;
    }

    public CalendarEventResponse toResponse(CalendarEvent entity) {
        CalendarEventResponse r = new CalendarEventResponse();
        r.setId(entity.getId());
        r.setCourseId(entity.getCourseId());
        r.setTitle(entity.getTitle());
        r.setDescription(entity.getDescription());
        r.setEventType(entity.getEventType());
        r.setStartAt(entity.getStartAt());
        r.setEndAt(entity.getEndAt());
        r.setCreatedBy(entity.getCreatedBy());
        return r;
    }

    public void updateEntity(CalendarEvent entity, CalendarEventRequest request) {
        entity.setCourseId(request.getCourseId());
        entity.setTitle(request.getTitle());
        entity.setDescription(request.getDescription());
        entity.setEventType(request.getEventType());
        entity.setStartAt(request.getStartAt());
        entity.setEndAt(request.getEndAt());
        entity.setCreatedBy(request.getCreatedBy());
    }
}
