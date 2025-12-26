package com.example.journal.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class EnrollmentResponse {
    private Long id;
    private Long courseId;
    private Long groupId;
    private Long studentId;
    private LocalDateTime enrolledAt;
    private String status;
}
