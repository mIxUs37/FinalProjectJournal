package com.example.journal.service.impl;

import com.example.journal.dto.request.EnrollmentRequest;
import com.example.journal.dto.response.EnrollmentResponse;
import com.example.journal.entity.Enrollment;
import com.example.journal.mapper.EnrollmentMapper;
import com.example.journal.repository.EnrollmentRepository;
import com.example.journal.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final EnrollmentMapper enrollmentMapper;

    @Override
    public EnrollmentResponse create(EnrollmentRequest request) {
        Enrollment e = enrollmentMapper.toEntity(request);
        Enrollment saved = enrollmentRepository.save(e);
        return enrollmentMapper.toResponse(saved);
    }

    @Override
    public EnrollmentResponse getById(Long id) {
        Enrollment e = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        return enrollmentMapper.toResponse(e);
    }

    @Override
    public List<EnrollmentResponse> getAll() {
        return enrollmentRepository.findAll().stream()
                .map(enrollmentMapper::toResponse)
                .toList();
    }

    @Override
    public List<EnrollmentResponse> getByCourseId(Long courseId) {
        return enrollmentRepository.findAllByCourseId(courseId).stream()
                .map(enrollmentMapper::toResponse)
                .toList();
    }

    @Override
    public List<EnrollmentResponse> getByGroupId(Long groupId) {
        return enrollmentRepository.findAllByGroupId(groupId).stream()
                .map(enrollmentMapper::toResponse)
                .toList();
    }

    @Override
    public List<EnrollmentResponse> getByStudentId(Long studentId) {
        return enrollmentRepository.findAllByStudentId(studentId).stream()
                .map(enrollmentMapper::toResponse)
                .toList();
    }

    @Override
    public EnrollmentResponse update(Long id, EnrollmentRequest request) {
        Enrollment e = enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        enrollmentMapper.updateEntity(e, request);
        Enrollment saved = enrollmentRepository.save(e);
        return enrollmentMapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (!enrollmentRepository.existsById(id)) {
            throw new RuntimeException("Enrollment not found");
        }
        enrollmentRepository.deleteById(id);
    }
}
