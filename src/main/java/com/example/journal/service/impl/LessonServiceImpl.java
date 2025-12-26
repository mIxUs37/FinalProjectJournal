package com.example.journal.service.impl;

import com.example.journal.dto.request.LessonRequest;
import com.example.journal.dto.response.LessonResponse;
import com.example.journal.entity.Lesson;
import com.example.journal.mapper.LessonMapper;
import com.example.journal.repository.LessonRepository;
import com.example.journal.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {

    private final LessonRepository lessonRepository;
    private final LessonMapper lessonMapper;

    @Override
    public LessonResponse create(LessonRequest request) {
        Lesson l = lessonMapper.toEntity(request);
        Lesson saved = lessonRepository.save(l);
        return lessonMapper.toResponse(saved);
    }

    @Override
    public LessonResponse getById(Long id) {
        Lesson l = lessonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));
        return lessonMapper.toResponse(l);
    }

    @Override
    public List<LessonResponse> getAll() {
        return lessonRepository.findAll().stream()
                .map(lessonMapper::toResponse)
                .toList();
    }

    @Override
    public List<LessonResponse> getByModuleId(Long moduleId) {
        return lessonRepository.findAllByModuleId(moduleId).stream()
                .map(lessonMapper::toResponse)
                .toList();
    }

    @Override
    public LessonResponse update(Long id, LessonRequest request) {
        Lesson l = lessonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));
        lessonMapper.updateEntity(l, request);
        Lesson saved = lessonRepository.save(l);
        return lessonMapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (!lessonRepository.existsById(id)) {
            throw new RuntimeException("Lesson not found");
        }
        lessonRepository.deleteById(id);
    }
}
