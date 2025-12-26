package com.example.journal.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class CourseResponse {
    private Long id;
    private String title;
    private String description;
    private Long teacherId;
    private Boolean isActive;
    private LocalDateTime createdAt;
}
