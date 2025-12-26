package com.example.journal.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ModuleResponse {
    private Long id;
    private Long courseId;
    private String title;
    private Integer orderIndex;
}
