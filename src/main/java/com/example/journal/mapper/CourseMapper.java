package com.example.journal.mapper;

import com.example.journal.dto.request.CourseRequest;
import com.example.journal.dto.response.CourseResponse;
import com.example.journal.entity.Course;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {

    public Course toEntity(CourseRequest request) {
        Course c = new Course();
        c.setTitle(request.getTitle());
        c.setDescription(request.getDescription());
        c.setTeacherId(request.getTeacherId());
        return c;
    }

    public CourseResponse toResponse(Course entity) {
        CourseResponse r = new CourseResponse();
        r.setId(entity.getId());
        r.setTitle(entity.getTitle());
        r.setDescription(entity.getDescription());
        r.setTeacherId(entity.getTeacherId());
        r.setIsActive(entity.getIsActive());
        r.setCreatedAt(entity.getCreatedAt());
        return r;
    }

    public void updateEntity(Course entity, CourseRequest request) {
        entity.setTitle(request.getTitle());
        entity.setDescription(request.getDescription());
        entity.setTeacherId(request.getTeacherId());
    }
}
