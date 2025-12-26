package com.example.journal.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class GradeResponse {
    private Long id;
    private Long submissionId;
    private Long teacherId;
    private Integer score;
    private String feedback;
    private LocalDateTime gradedAt;
}
