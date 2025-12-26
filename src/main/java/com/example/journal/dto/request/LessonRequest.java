package com.example.journal.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LessonRequest {

    @NotNull
    private Long moduleId;

    @NotBlank
    @Size(max = 150)
    private String title;

    private String content;

    @NotNull
    private Integer orderIndex;
}
