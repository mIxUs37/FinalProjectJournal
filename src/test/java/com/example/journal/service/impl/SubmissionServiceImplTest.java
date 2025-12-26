package com.example.journal.service.impl;

import com.example.journal.dto.request.SubmissionRequest;
import com.example.journal.dto.response.SubmissionResponse;
import com.example.journal.entity.Submission;
import com.example.journal.mapper.SubmissionMapper;
import com.example.journal.repository.SubmissionRepository;
import com.example.journal.service.impl.SubmissionServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SubmissionServiceImplTest {

    private SubmissionRepository repo;
    private SubmissionMapper mapper;
    private SubmissionServiceImpl service;

    @BeforeEach
    void setUp() {
        repo = mock(SubmissionRepository.class);
        mapper = mock(SubmissionMapper.class);
        service = new SubmissionServiceImpl(repo, mapper);
    }

    private SubmissionRequest sampleRequest() {
        SubmissionRequest r = new SubmissionRequest();
        r.setAssignmentId(10L);
        r.setStudentId(200L);
        r.setContent("my answer");
        r.setFileUrl("https://files/test.pdf");
        return r;
    }

    private Submission sampleEntity(Long id) {
        Submission s = new Submission();
        s.setId(id);
        s.setAssignmentId(10L);
        s.setStudentId(200L);
        s.setContent("my answer");
        s.setFileUrl("https://files/test.pdf");
        s.setSubmittedAt(LocalDateTime.of(2026, 1, 1, 10, 0));
        s.setStatus("SUBMITTED");
        return s;
    }

    private SubmissionResponse sampleResponse(Long id) {
        SubmissionResponse r = new SubmissionResponse();
        r.setId(id);
        r.setAssignmentId(10L);
        r.setStudentId(200L);
        r.setContent("my answer");
        r.setFileUrl("https://files/test.pdf");
        r.setSubmittedAt(LocalDateTime.of(2026, 1, 1, 10, 0));
        r.setStatus("SUBMITTED");
        return r;
    }

    // -------------------------
    // 1) data persistence: create
    // -------------------------
    @Test
    void create_shouldMapSaveAndReturnResponse() {
        SubmissionRequest req = sampleRequest();
        Submission entity = sampleEntity(null);
        Submission saved = sampleEntity(1L);
        SubmissionResponse resp = sampleResponse(1L);

        when(mapper.toEntity(req)).thenReturn(entity);
        when(repo.save(entity)).thenReturn(saved);
        when(mapper.toResponse(saved)).thenReturn(resp);

        SubmissionResponse result = service.create(req);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(10L, result.getAssignmentId());
        assertEquals(200L, result.getStudentId());

        verify(mapper).toEntity(req);
        verify(repo).save(entity);
        verify(mapper).toResponse(saved);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 2) data retrieval: getById (found)
    // -------------------------
    @Test
    void getById_shouldReturnResponse_whenFound() {
        Submission entity = sampleEntity(5L);
        SubmissionResponse resp = sampleResponse(5L);

        when(repo.findById(5L)).thenReturn(Optional.of(entity));
        when(mapper.toResponse(entity)).thenReturn(resp);

        SubmissionResponse result = service.getById(5L);

        assertEquals(5L, result.getId());

        verify(repo).findById(5L);
        verify(mapper).toResponse(entity);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 3) business logic: getById (not found)
    // -------------------------
    @Test
    void getById_shouldThrow_whenNotFound() {
        when(repo.findById(999L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getById(999L));
        assertEquals("Submission not found", ex.getMessage());

        verify(repo).findById(999L);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 4) data retrieval: getAll
    // -------------------------
    @Test
    void getAll_shouldReturnMappedList() {
        Submission s1 = sampleEntity(1L);
        Submission s2 = sampleEntity(2L);

        when(repo.findAll()).thenReturn(List.of(s1, s2));
        when(mapper.toResponse(s1)).thenReturn(sampleResponse(1L));
        when(mapper.toResponse(s2)).thenReturn(sampleResponse(2L));

        List<SubmissionResponse> result = service.getAll();

        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals(2L, result.get(1).getId());

        verify(repo).findAll();
        verify(mapper).toResponse(s1);
        verify(mapper).toResponse(s2);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 5) data retrieval: getByAssignmentId
    // -------------------------
    @Test
    void getByAssignmentId_shouldReturnMappedList() {
        Submission s1 = sampleEntity(1L);

        when(repo.findAllByAssignmentId(10L)).thenReturn(List.of(s1));
        when(mapper.toResponse(s1)).thenReturn(sampleResponse(1L));

        List<SubmissionResponse> result = service.getByAssignmentId(10L);

        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getId());

        verify(repo).findAllByAssignmentId(10L);
        verify(mapper).toResponse(s1);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 6) data retrieval: getByStudentId
    // -------------------------
    @Test
    void getByStudentId_shouldReturnMappedList() {
        Submission s1 = sampleEntity(1L);

        when(repo.findAllByStudentId(200L)).thenReturn(List.of(s1));
        when(mapper.toResponse(s1)).thenReturn(sampleResponse(1L));

        List<SubmissionResponse> result = service.getByStudentId(200L);

        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getId());

        verify(repo).findAllByStudentId(200L);
        verify(mapper).toResponse(s1);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 7) data persistence + business logic: update (found)
    // -------------------------
    @Test
    void update_shouldUpdateSaveAndReturnResponse() {
        SubmissionRequest req = sampleRequest();
        Submission existing = sampleEntity(7L);
        Submission saved = sampleEntity(7L);
        SubmissionResponse resp = sampleResponse(7L);

        when(repo.findById(7L)).thenReturn(Optional.of(existing));
        when(repo.save(existing)).thenReturn(saved);
        when(mapper.toResponse(saved)).thenReturn(resp);

        SubmissionResponse result = service.update(7L, req);

        assertEquals(7L, result.getId());

        verify(repo).findById(7L);
        verify(mapper).updateEntity(existing, req);
        verify(repo).save(existing);
        verify(mapper).toResponse(saved);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 8) business logic: update (not found)
    // -------------------------
    @Test
    void update_shouldThrow_whenNotFound() {
        when(repo.findById(404L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.update(404L, sampleRequest()));
        assertEquals("Submission not found", ex.getMessage());

        verify(repo).findById(404L);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 9) data persistence: delete (exists)
    // -------------------------
    @Test
    void delete_shouldCallDeleteById_whenExists() {
        when(repo.existsById(3L)).thenReturn(true);

        service.delete(3L);

        verify(repo).existsById(3L);
        verify(repo).deleteById(3L);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 10) business logic: delete (not found)
    // -------------------------
    @Test
    void delete_shouldThrow_whenNotFound() {
        when(repo.existsById(123L)).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.delete(123L));
        assertEquals("Submission not found", ex.getMessage());

        verify(repo).existsById(123L);
        verifyNoMoreInteractions(repo, mapper);
    }
}
