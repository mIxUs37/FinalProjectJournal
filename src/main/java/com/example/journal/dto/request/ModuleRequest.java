package com.example.journal.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ModuleRequest {

    @NotNull
    private Long courseId;

    @NotBlank
    @Size(max = 120)
    private String title;

    @NotNull
    private Integer orderIndex;
}
