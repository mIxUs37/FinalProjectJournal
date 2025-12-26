package com.example.journal.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class AssignmentRequest {

    @NotNull
    private Long lessonId;

    @NotBlank
    @Size(max = 160)
    private String title;

    private String description;

    @NotNull
    private LocalDateTime deadline;

    @NotNull
    @Min(1)
    private Integer maxScore;
}
