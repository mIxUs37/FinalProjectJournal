package com.example.journal.mapper;

import com.example.journal.dto.request.StudyGroupRequest;
import com.example.journal.dto.response.StudyGroupResponse;
import com.example.journal.entity.StudyGroup;
import org.springframework.stereotype.Component;

@Component
public class StudyGroupMapper {

    public StudyGroup toEntity(StudyGroupRequest request) {
        StudyGroup g = new StudyGroup();
        g.setName(request.getName());
        g.setYear(request.getYear());
        g.setFaculty(request.getFaculty());
        return g;
    }

    public StudyGroupResponse toResponse(StudyGroup entity) {
        StudyGroupResponse r = new StudyGroupResponse();
        r.setId(entity.getId());
        r.setName(entity.getName());
        r.setYear(entity.getYear());
        r.setFaculty(entity.getFaculty());
        r.setIsActive(entity.getIsActive());
        return r;
    }

    public void updateEntity(StudyGroup entity, StudyGroupRequest request) {
        entity.setName(request.getName());
        entity.setYear(request.getYear());
        entity.setFaculty(request.getFaculty());
    }
}
