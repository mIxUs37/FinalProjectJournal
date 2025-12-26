package com.example.journal.mapper;

import com.example.journal.dto.request.GradeRequest;
import com.example.journal.dto.response.GradeResponse;
import com.example.journal.entity.Grade;
import org.springframework.stereotype.Component;

@Component
public class GradeMapper {

    public Grade toEntity(GradeRequest request) {
        Grade g = new Grade();
        g.setSubmissionId(request.getSubmissionId());
        g.setTeacherId(request.getTeacherId());
        g.setScore(request.getScore());
        g.setFeedback(request.getFeedback());
        return g;
    }

    public GradeResponse toResponse(Grade entity) {
        GradeResponse r = new GradeResponse();
        r.setId(entity.getId());
        r.setSubmissionId(entity.getSubmissionId());
        r.setTeacherId(entity.getTeacherId());
        r.setScore(entity.getScore());
        r.setFeedback(entity.getFeedback());
        r.setGradedAt(entity.getGradedAt());
        return r;
    }

    public void updateEntity(Grade entity, GradeRequest request) {
        entity.setSubmissionId(request.getSubmissionId());
        entity.setTeacherId(request.getTeacherId());
        entity.setScore(request.getScore());
        entity.setFeedback(request.getFeedback());
    }
}
