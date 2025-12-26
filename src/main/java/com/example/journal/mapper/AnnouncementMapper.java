package com.example.journal.mapper;

import com.example.journal.dto.request.AnnouncementRequest;
import com.example.journal.dto.response.AnnouncementResponse;
import com.example.journal.entity.Announcement;
import org.springframework.stereotype.Component;

@Component
public class AnnouncementMapper {

    public Announcement toEntity(AnnouncementRequest request) {
        Announcement a = new Announcement();
        a.setCourseId(request.getCourseId());
        a.setAuthorId(request.getAuthorId());
        a.setTitle(request.getTitle());
        a.setMessage(request.getMessage());
        a.setIsPublished(request.getIsPublished());
        return a;
    }

    public AnnouncementResponse toResponse(Announcement entity) {
        AnnouncementResponse r = new AnnouncementResponse();
        r.setId(entity.getId());
        r.setCourseId(entity.getCourseId());
        r.setAuthorId(entity.getAuthorId());
        r.setTitle(entity.getTitle());
        r.setMessage(entity.getMessage());
        r.setCreatedAt(entity.getCreatedAt());
        r.setIsPublished(entity.getIsPublished());
        return r;
    }

    public void updateEntity(Announcement entity, AnnouncementRequest request) {
        entity.setCourseId(request.getCourseId());
        entity.setAuthorId(request.getAuthorId());
        entity.setTitle(request.getTitle());
        entity.setMessage(request.getMessage());
        entity.setIsPublished(request.getIsPublished());
    }
}
