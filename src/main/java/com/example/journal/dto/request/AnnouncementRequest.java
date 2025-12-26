package com.example.journal.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnnouncementRequest {

    @NotNull
    private Long courseId;

    @NotNull
    private Long authorId;

    @NotBlank
    @Size(max = 160)
    private String title;

    @NotBlank
    private String message;

    @NotNull
    private Boolean isPublished;
}
