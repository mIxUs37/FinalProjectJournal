package com.example.journal.service.impl;

import com.example.journal.dto.request.AssignmentRequest;
import com.example.journal.dto.response.AssignmentResponse;
import com.example.journal.entity.Assignment;
import com.example.journal.mapper.AssignmentMapper;
import com.example.journal.repository.AssignmentRepository;
import com.example.journal.service.AssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssignmentServiceImpl implements AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final AssignmentMapper assignmentMapper;

    @Override
    public AssignmentResponse create(AssignmentRequest request) {
        Assignment a = assignmentMapper.toEntity(request);
        Assignment saved = assignmentRepository.save(a);
        return assignmentMapper.toResponse(saved);
    }

    @Override
    public AssignmentResponse getById(Long id) {
        Assignment a = assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));
        return assignmentMapper.toResponse(a);
    }

    @Override
    public List<AssignmentResponse> getAll() {
        return assignmentRepository.findAll().stream()
                .map(assignmentMapper::toResponse)
                .toList();
    }

    @Override
    public List<AssignmentResponse> getByLessonId(Long lessonId) {
        return assignmentRepository.findAllByLessonId(lessonId).stream()
                .map(assignmentMapper::toResponse)
                .toList();
    }

    @Override
    public AssignmentResponse update(Long id, AssignmentRequest request) {
        Assignment a = assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));
        assignmentMapper.updateEntity(a, request);
        Assignment saved = assignmentRepository.save(a);
        return assignmentMapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (!assignmentRepository.existsById(id)) {
            throw new RuntimeException("Assignment not found");
        }
        assignmentRepository.deleteById(id);
    }
}
