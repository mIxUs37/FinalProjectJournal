package com.example.journal.service.impl;

import com.example.journal.dto.request.GradeRequest;
import com.example.journal.dto.response.GradeResponse;
import com.example.journal.entity.Grade;
import com.example.journal.mapper.GradeMapper;
import com.example.journal.repository.GradeRepository;
import com.example.journal.service.GradeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GradeServiceImpl implements GradeService {

    private final GradeRepository gradeRepository;
    private final GradeMapper gradeMapper;

    @Override
    public GradeResponse create(GradeRequest request) {
        // 1 submission = 1 grade (у нас unique constraint)
        Grade g = gradeMapper.toEntity(request);
        Grade saved = gradeRepository.save(g);
        return gradeMapper.toResponse(saved);
    }

    @Override
    public GradeResponse getById(Long id) {
        Grade g = gradeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Grade not found"));
        return gradeMapper.toResponse(g);
    }

    @Override
    public GradeResponse getBySubmissionId(Long submissionId) {
        Grade g = gradeRepository.findBySubmissionId(submissionId)
                .orElseThrow(() -> new RuntimeException("Grade not found for submission"));
        return gradeMapper.toResponse(g);
    }

    @Override
    public List<GradeResponse> getAll() {
        return gradeRepository.findAll().stream()
                .map(gradeMapper::toResponse)
                .toList();
    }

    @Override
    public GradeResponse update(Long id, GradeRequest request) {
        Grade g = gradeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Grade not found"));
        gradeMapper.updateEntity(g, request);
        Grade saved = gradeRepository.save(g);
        return gradeMapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (!gradeRepository.existsById(id)) {
            throw new RuntimeException("Grade not found");
        }
        gradeRepository.deleteById(id);
    }


}
