package com.example.journal.mapper;

import com.example.journal.dto.request.SubmissionRequest;
import com.example.journal.dto.response.SubmissionResponse;
import com.example.journal.entity.Submission;
import org.springframework.stereotype.Component;

@Component
public class SubmissionMapper {

    public Submission toEntity(SubmissionRequest request) {
        Submission s = new Submission();
        s.setAssignmentId(request.getAssignmentId());
        s.setStudentId(request.getStudentId());
        s.setContent(request.getContent());
        s.setFileUrl(request.getFileUrl());
        return s;
    }

    public SubmissionResponse toResponse(Submission entity) {
        SubmissionResponse r = new SubmissionResponse();
        r.setId(entity.getId());
        r.setAssignmentId(entity.getAssignmentId());
        r.setStudentId(entity.getStudentId());
        r.setContent(entity.getContent());
        r.setFileUrl(entity.getFileUrl());
        r.setSubmittedAt(entity.getSubmittedAt());
        r.setStatus(entity.getStatus());
        return r;
    }

    public void updateEntity(Submission entity, SubmissionRequest request) {
        entity.setAssignmentId(request.getAssignmentId());
        entity.setStudentId(request.getStudentId());
        entity.setContent(request.getContent());
        entity.setFileUrl(request.getFileUrl());
    }
}
