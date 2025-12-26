package com.example.journal.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class CalendarEventResponse {
    private Long id;
    private Long courseId;
    private String title;
    private String description;
    private String eventType;
    private LocalDateTime startAt;
    private LocalDateTime endAt;
    private Long createdBy;
}
