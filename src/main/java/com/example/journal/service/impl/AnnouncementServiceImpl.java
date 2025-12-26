package com.example.journal.service.impl;

import com.example.journal.dto.request.AnnouncementRequest;
import com.example.journal.dto.response.AnnouncementResponse;
import com.example.journal.entity.Announcement;
import com.example.journal.mapper.AnnouncementMapper;
import com.example.journal.repository.AnnouncementRepository;
import com.example.journal.service.AnnouncementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnnouncementServiceImpl implements AnnouncementService {

    private final AnnouncementRepository announcementRepository;
    private final AnnouncementMapper announcementMapper;

    @Override
    public AnnouncementResponse create(AnnouncementRequest request) {
        Announcement a = announcementMapper.toEntity(request);
        Announcement saved = announcementRepository.save(a);
        return announcementMapper.toResponse(saved);
    }

    @Override
    public AnnouncementResponse getById(Long id) {
        Announcement a = announcementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Announcement not found"));
        return announcementMapper.toResponse(a);
    }

    @Override
    public List<AnnouncementResponse> getAll() {
        return announcementRepository.findAll().stream()
                .map(announcementMapper::toResponse)
                .toList();
    }

    @Override
    public List<AnnouncementResponse> getByCourseId(Long courseId) {
        return announcementRepository.findAllByCourseId(courseId).stream()
                .map(announcementMapper::toResponse)
                .toList();
    }

    @Override
    public AnnouncementResponse update(Long id, AnnouncementRequest request) {
        Announcement a = announcementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Announcement not found"));
        announcementMapper.updateEntity(a, request);
        Announcement saved = announcementRepository.save(a);
        return announcementMapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (!announcementRepository.existsById(id)) {
            throw new RuntimeException("Announcement not found");
        }
        announcementRepository.deleteById(id);
    }
}
