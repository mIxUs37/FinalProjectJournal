package com.example.journal.service;

import com.example.journal.dto.request.AnnouncementRequest;
import com.example.journal.dto.response.AnnouncementResponse;

import java.util.List;

public interface AnnouncementService {
    AnnouncementResponse create(AnnouncementRequest request);
    AnnouncementResponse getById(Long id);
    List<AnnouncementResponse> getAll();
    List<AnnouncementResponse> getByCourseId(Long courseId);
    AnnouncementResponse update(Long id, AnnouncementRequest request);
    void delete(Long id);
}
