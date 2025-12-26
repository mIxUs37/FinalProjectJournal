package com.example.journal.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LessonResponse {
    private Long id;
    private Long moduleId;
    private String title;
    private String content;
    private Integer orderIndex;
}
