package com.example.journal.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class AssignmentResponse {
    private Long id;
    private Long lessonId;
    private String title;
    private String description;
    private LocalDateTime deadline;
    private Integer maxScore;
}
