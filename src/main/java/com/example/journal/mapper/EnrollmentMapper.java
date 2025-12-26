package com.example.journal.mapper;

import com.example.journal.dto.request.EnrollmentRequest;
import com.example.journal.dto.response.EnrollmentResponse;
import com.example.journal.entity.Enrollment;
import org.springframework.stereotype.Component;

@Component
public class EnrollmentMapper {

    public Enrollment toEntity(EnrollmentRequest request) {
        Enrollment e = new Enrollment();
        e.setCourseId(request.getCourseId());
        e.setGroupId(request.getGroupId());
        e.setStudentId(request.getStudentId());
        return e;
    }

    public EnrollmentResponse toResponse(Enrollment entity) {
        EnrollmentResponse r = new EnrollmentResponse();
        r.setId(entity.getId());
        r.setCourseId(entity.getCourseId());
        r.setGroupId(entity.getGroupId());
        r.setStudentId(entity.getStudentId());
        r.setEnrolledAt(entity.getEnrolledAt());
        r.setStatus(entity.getStatus());
        return r;
    }

    public void updateEntity(Enrollment entity, EnrollmentRequest request) {
        entity.setCourseId(request.getCourseId());
        entity.setGroupId(request.getGroupId());
        entity.setStudentId(request.getStudentId());
    }
}
