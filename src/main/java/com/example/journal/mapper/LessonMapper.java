package com.example.journal.mapper;

import com.example.journal.dto.request.LessonRequest;
import com.example.journal.dto.response.LessonResponse;
import com.example.journal.entity.Lesson;
import org.springframework.stereotype.Component;

@Component
public class LessonMapper {

    public Lesson toEntity(LessonRequest request) {
        Lesson l = new Lesson();
        l.setModuleId(request.getModuleId());
        l.setTitle(request.getTitle());
        l.setContent(request.getContent());
        l.setOrderIndex(request.getOrderIndex());
        return l;
    }

    public LessonResponse toResponse(Lesson entity) {
        LessonResponse r = new LessonResponse();
        r.setId(entity.getId());
        r.setModuleId(entity.getModuleId());
        r.setTitle(entity.getTitle());
        r.setContent(entity.getContent());
        r.setOrderIndex(entity.getOrderIndex());
        return r;
    }

    public void updateEntity(Lesson entity, LessonRequest request) {
        entity.setModuleId(request.getModuleId());
        entity.setTitle(request.getTitle());
        entity.setContent(request.getContent());
        entity.setOrderIndex(request.getOrderIndex());
    }
}
