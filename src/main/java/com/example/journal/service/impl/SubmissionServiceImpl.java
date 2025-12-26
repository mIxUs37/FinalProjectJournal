package com.example.journal.service.impl;

import com.example.journal.dto.request.SubmissionRequest;
import com.example.journal.dto.response.SubmissionResponse;
import com.example.journal.entity.Submission;
import com.example.journal.mapper.SubmissionMapper;
import com.example.journal.repository.SubmissionRepository;
import com.example.journal.service.SubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubmissionServiceImpl implements SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final SubmissionMapper submissionMapper;

    @Override
    public SubmissionResponse create(SubmissionRequest request) {
        Submission s = submissionMapper.toEntity(request);
        Submission saved = submissionRepository.save(s);
        return submissionMapper.toResponse(saved);
    }

    @Override
    public SubmissionResponse getById(Long id) {
        Submission s = submissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
        return submissionMapper.toResponse(s);
    }

    @Override
    public List<SubmissionResponse> getAll() {
        return submissionRepository.findAll().stream()
                .map(submissionMapper::toResponse)
                .toList();
    }

    @Override
    public List<SubmissionResponse> getByAssignmentId(Long assignmentId) {
        return submissionRepository.findAllByAssignmentId(assignmentId).stream()
                .map(submissionMapper::toResponse)
                .toList();
    }

    @Override
    public List<SubmissionResponse> getByStudentId(Long studentId) {
        return submissionRepository.findAllByStudentId(studentId).stream()
                .map(submissionMapper::toResponse)
                .toList();
    }

    @Override
    public SubmissionResponse update(Long id, SubmissionRequest request) {
        Submission s = submissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
        submissionMapper.updateEntity(s, request);
        Submission saved = submissionRepository.save(s);
        return submissionMapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (!submissionRepository.existsById(id)) {
            throw new RuntimeException("Submission not found");
        }
        submissionRepository.deleteById(id);
    }
}
