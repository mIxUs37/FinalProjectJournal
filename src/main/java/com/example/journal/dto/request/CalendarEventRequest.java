package com.example.journal.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class CalendarEventRequest {

    @NotNull
    private Long courseId;

    @NotBlank
    @Size(max = 160)
    private String title;

    private String description;

    @NotBlank
    @Size(max = 30)
    private String eventType;

    @NotNull
    private LocalDateTime startAt;

    private LocalDateTime endAt;

    @NotNull
    private Long createdBy;
}
