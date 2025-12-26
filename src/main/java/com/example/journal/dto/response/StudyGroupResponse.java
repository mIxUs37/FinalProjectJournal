package com.example.journal.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudyGroupResponse {
    private Long id;
    private String name;
    private Integer year;
    private String faculty;
    private Boolean isActive;
}
