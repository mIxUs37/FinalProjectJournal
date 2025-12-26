package com.example.journal.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EnrollmentRequest {

    @NotNull
    private Long courseId;

    @NotNull
    private Long groupId;

    @NotNull
    private Long studentId;
}
