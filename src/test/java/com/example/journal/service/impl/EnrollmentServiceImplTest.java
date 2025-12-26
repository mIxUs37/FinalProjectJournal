package com.example.journal.service.impl;

import com.example.journal.dto.request.EnrollmentRequest;
import com.example.journal.dto.response.EnrollmentResponse;
import com.example.journal.entity.Enrollment;
import com.example.journal.mapper.EnrollmentMapper;
import com.example.journal.repository.EnrollmentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceImplTest {

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @Mock
    private EnrollmentMapper enrollmentMapper;

    @InjectMocks
    private EnrollmentServiceImpl enrollmentService;

    private EnrollmentRequest sampleRequest() {
        EnrollmentRequest r = new EnrollmentRequest();
        r.setCourseId(1L);
        r.setGroupId(10L);
        r.setStudentId(100L);
        return r;
    }

    private Enrollment sampleEntity() {
        Enrollment e = new Enrollment();
        e.setCourseId(1L);
        e.setGroupId(10L);
        e.setStudentId(100L);
        e.setEnrolledAt(LocalDateTime.now());
        e.setStatus("ACTIVE");
        return e;
    }

    @Test
    void create_shouldMapSaveAndReturnResponse() {
        EnrollmentRequest req = sampleRequest();
        Enrollment entity = sampleEntity();
        Enrollment saved = sampleEntity();
        EnrollmentResponse resp = new EnrollmentResponse(); // если DTO другой — можно заменить на mock()

        when(enrollmentMapper.toEntity(req)).thenReturn(entity);
        when(enrollmentRepository.save(entity)).thenReturn(saved);
        when(enrollmentMapper.toResponse(saved)).thenReturn(resp);

        EnrollmentResponse result = enrollmentService.create(req);

        assertSame(resp, result);
        verify(enrollmentMapper).toEntity(req);
        verify(enrollmentRepository).save(entity);
        verify(enrollmentMapper).toResponse(saved);
    }

    @Test
    void getById_shouldReturnResponse_whenFound() {
        Long id = 5L;
        Enrollment e = sampleEntity();
        EnrollmentResponse resp = new EnrollmentResponse();

        when(enrollmentRepository.findById(id)).thenReturn(Optional.of(e));
        when(enrollmentMapper.toResponse(e)).thenReturn(resp);

        EnrollmentResponse result = enrollmentService.getById(id);

        assertSame(resp, result);
        verify(enrollmentRepository).findById(id);
        verify(enrollmentMapper).toResponse(e);
    }

    @Test
    void getById_shouldThrow_whenNotFound() {
        Long id = 5L;
        when(enrollmentRepository.findById(id)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> enrollmentService.getById(id));
        assertEquals("Enrollment not found", ex.getMessage());

        verify(enrollmentRepository).findById(id);
        verifyNoInteractions(enrollmentMapper);
    }

    @Test
    void getAll_shouldMapAllEntitiesToResponses() {
        Enrollment e1 = sampleEntity();
        Enrollment e2 = sampleEntity();
        e2.setStudentId(101L);

        EnrollmentResponse r1 = new EnrollmentResponse();
        EnrollmentResponse r2 = new EnrollmentResponse();

        when(enrollmentRepository.findAll()).thenReturn(List.of(e1, e2));
        when(enrollmentMapper.toResponse(e1)).thenReturn(r1);
        when(enrollmentMapper.toResponse(e2)).thenReturn(r2);

        List<EnrollmentResponse> result = enrollmentService.getAll();

        assertEquals(2, result.size());
        assertSame(r1, result.get(0));
        assertSame(r2, result.get(1));

        verify(enrollmentRepository).findAll();
        verify(enrollmentMapper).toResponse(e1);
        verify(enrollmentMapper).toResponse(e2);
    }

    @Test
    void getByCourseId_shouldCallRepoAndMap() {
        Long courseId = 1L;

        Enrollment e1 = sampleEntity();
        Enrollment e2 = sampleEntity();
        e2.setStudentId(101L);

        EnrollmentResponse r1 = new EnrollmentResponse();
        EnrollmentResponse r2 = new EnrollmentResponse();

        when(enrollmentRepository.findAllByCourseId(courseId)).thenReturn(List.of(e1, e2));
        when(enrollmentMapper.toResponse(e1)).thenReturn(r1);
        when(enrollmentMapper.toResponse(e2)).thenReturn(r2);

        List<EnrollmentResponse> result = enrollmentService.getByCourseId(courseId);

        assertEquals(2, result.size());
        verify(enrollmentRepository).findAllByCourseId(courseId);
        verify(enrollmentMapper).toResponse(e1);
        verify(enrollmentMapper).toResponse(e2);
    }

    @Test
    void getByGroupId_shouldCallRepoAndMap() {
        Long groupId = 10L;

        Enrollment e1 = sampleEntity();
        Enrollment e2 = sampleEntity();
        e2.setStudentId(101L);

        EnrollmentResponse r1 = new EnrollmentResponse();
        EnrollmentResponse r2 = new EnrollmentResponse();

        when(enrollmentRepository.findAllByGroupId(groupId)).thenReturn(List.of(e1, e2));
        when(enrollmentMapper.toResponse(e1)).thenReturn(r1);
        when(enrollmentMapper.toResponse(e2)).thenReturn(r2);

        List<EnrollmentResponse> result = enrollmentService.getByGroupId(groupId);

        assertEquals(2, result.size());
        verify(enrollmentRepository).findAllByGroupId(groupId);
        verify(enrollmentMapper).toResponse(e1);
        verify(enrollmentMapper).toResponse(e2);
    }

    @Test
    void getByStudentId_shouldCallRepoAndMap() {
        Long studentId = 100L;

        Enrollment e1 = sampleEntity();
        Enrollment e2 = sampleEntity();
        e2.setStudentId(101L);

        EnrollmentResponse r1 = new EnrollmentResponse();
        EnrollmentResponse r2 = new EnrollmentResponse();

        when(enrollmentRepository.findAllByStudentId(studentId)).thenReturn(List.of(e1));
        when(enrollmentMapper.toResponse(e1)).thenReturn(r1);

        List<EnrollmentResponse> result = enrollmentService.getByStudentId(studentId);

        assertEquals(1, result.size());
        assertSame(r1, result.get(0));

        verify(enrollmentRepository).findAllByStudentId(studentId);
        verify(enrollmentMapper).toResponse(e1);
        verify(enrollmentMapper, never()).toResponse(e2);
    }

    @Test
    void update_shouldFindUpdateSaveAndReturnResponse() {
        Long id = 7L;
        EnrollmentRequest req = sampleRequest();
        Enrollment existing = sampleEntity();
        Enrollment saved = sampleEntity();
        saved.setStatus("INACTIVE");
        EnrollmentResponse resp = new EnrollmentResponse();

        when(enrollmentRepository.findById(id)).thenReturn(Optional.of(existing));
        when(enrollmentRepository.save(existing)).thenReturn(saved);
        when(enrollmentMapper.toResponse(saved)).thenReturn(resp);

        EnrollmentResponse result = enrollmentService.update(id, req);

        assertSame(resp, result);
        verify(enrollmentRepository).findById(id);
        verify(enrollmentMapper).updateEntity(existing, req);
        verify(enrollmentRepository).save(existing);
        verify(enrollmentMapper).toResponse(saved);
    }

    @Test
    void update_shouldThrow_whenNotFound() {
        Long id = 7L;
        EnrollmentRequest req = sampleRequest();

        when(enrollmentRepository.findById(id)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> enrollmentService.update(id, req));
        assertEquals("Enrollment not found", ex.getMessage());

        verify(enrollmentRepository).findById(id);
        verifyNoInteractions(enrollmentMapper);
        verify(enrollmentRepository, never()).save(any());
    }

    @Test
    void delete_shouldDelete_whenExists() {
        Long id = 9L;
        when(enrollmentRepository.existsById(id)).thenReturn(true);

        enrollmentService.delete(id);

        verify(enrollmentRepository).existsById(id);
        verify(enrollmentRepository).deleteById(id);
    }

    @Test
    void delete_shouldThrow_whenNotFound() {
        Long id = 9L;
        when(enrollmentRepository.existsById(id)).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> enrollmentService.delete(id));
        assertEquals("Enrollment not found", ex.getMessage());

        verify(enrollmentRepository).existsById(id);
        verify(enrollmentRepository, never()).deleteById(anyLong());
    }
}
