package com.example.journal.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SubmissionRequest {

    @NotNull
    private Long assignmentId;

    @NotNull
    private Long studentId;

    private String content;

    @Size(max = 500)
    private String fileUrl;
}
