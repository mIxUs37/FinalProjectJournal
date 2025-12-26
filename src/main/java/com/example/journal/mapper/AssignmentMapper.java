package com.example.journal.mapper;

import com.example.journal.dto.request.AssignmentRequest;
import com.example.journal.dto.response.AssignmentResponse;
import com.example.journal.entity.Assignment;
import org.springframework.stereotype.Component;

@Component
public class AssignmentMapper {

    public Assignment toEntity(AssignmentRequest request) {
        Assignment a = new Assignment();
        a.setLessonId(request.getLessonId());
        a.setTitle(request.getTitle());
        a.setDescription(request.getDescription());
        a.setDeadline(request.getDeadline());
        a.setMaxScore(request.getMaxScore());
        return a;
    }

    public AssignmentResponse toResponse(Assignment entity) {
        AssignmentResponse r = new AssignmentResponse();
        r.setId(entity.getId());
        r.setLessonId(entity.getLessonId());
        r.setTitle(entity.getTitle());
        r.setDescription(entity.getDescription());
        r.setDeadline(entity.getDeadline());
        r.setMaxScore(entity.getMaxScore());
        return r;
    }

    public void updateEntity(Assignment entity, AssignmentRequest request) {
        entity.setLessonId(request.getLessonId());
        entity.setTitle(request.getTitle());
        entity.setDescription(request.getDescription());
        entity.setDeadline(request.getDeadline());
        entity.setMaxScore(request.getMaxScore());
    }
}
