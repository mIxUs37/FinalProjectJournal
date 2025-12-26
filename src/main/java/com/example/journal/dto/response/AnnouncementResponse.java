package com.example.journal.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class AnnouncementResponse {
    private Long id;
    private Long courseId;
    private Long authorId;
    private String title;
    private String message;
    private LocalDateTime createdAt;
    private Boolean isPublished;
}
