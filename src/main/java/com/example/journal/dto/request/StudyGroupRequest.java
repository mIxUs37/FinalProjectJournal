package com.example.journal.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudyGroupRequest {

    @NotBlank
    @Size(max = 40)
    private String name;

    @NotNull
    private Integer year;

    @Size(max = 120)
    private String faculty;
}
