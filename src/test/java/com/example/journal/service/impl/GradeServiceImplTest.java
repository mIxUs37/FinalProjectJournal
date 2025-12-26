package com.example.journal.service.impl;

import com.example.journal.dto.request.GradeRequest;
import com.example.journal.dto.response.GradeResponse;
import com.example.journal.entity.Grade;
import com.example.journal.mapper.GradeMapper;
import com.example.journal.repository.GradeRepository;
import com.example.journal.service.impl.GradeServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GradeServiceImplTest {

    private GradeRepository repo;
    private GradeMapper mapper;
    private GradeServiceImpl service;

    @BeforeEach
    void setUp() {
        repo = mock(GradeRepository.class);
        mapper = mock(GradeMapper.class);
        service = new GradeServiceImpl(repo, mapper);
    }

    private GradeRequest sampleRequest() {
        GradeRequest r = new GradeRequest();
        r.setSubmissionId(100L);
        r.setTeacherId(777L);
        r.setScore(95);
        r.setFeedback("Good job");
        return r;
    }

    private Grade sampleEntity(Long id) {
        Grade g = new Grade();
        g.setId(id);
        g.setSubmissionId(100L);
        g.setTeacherId(777L);
        g.setScore(95);
        g.setFeedback("Good job");
        g.setGradedAt(LocalDateTime.of(2026, 1, 1, 10, 0));
        return g;
    }

    private GradeResponse sampleResponse(Long id) {
        GradeResponse r = new GradeResponse();
        r.setId(id);
        r.setSubmissionId(100L);
        r.setTeacherId(777L);
        r.setScore(95);
        r.setFeedback("Good job");
        r.setGradedAt(LocalDateTime.of(2026, 1, 1, 10, 0));
        return r;
    }

    // -------------------------
    // 1) data persistence: create
    // -------------------------
    @Test
    void create_shouldMapSaveAndReturnResponse() {
        GradeRequest req = sampleRequest();
        Grade entity = sampleEntity(null);
        Grade saved = sampleEntity(1L);
        GradeResponse resp = sampleResponse(1L);

        when(mapper.toEntity(req)).thenReturn(entity);
        when(repo.save(entity)).thenReturn(saved);
        when(mapper.toResponse(saved)).thenReturn(resp);

        GradeResponse result = service.create(req);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(100L, result.getSubmissionId());
        assertEquals(95, result.getScore());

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
        Grade entity = sampleEntity(5L);
        GradeResponse resp = sampleResponse(5L);

        when(repo.findById(5L)).thenReturn(Optional.of(entity));
        when(mapper.toResponse(entity)).thenReturn(resp);

        GradeResponse result = service.getById(5L);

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
        assertEquals("Grade not found", ex.getMessage());

        verify(repo).findById(999L);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 4) data retrieval: getBySubmissionId (found)
    // -------------------------
    @Test
    void getBySubmissionId_shouldReturnResponse_whenFound() {
        Grade entity = sampleEntity(10L);
        GradeResponse resp = sampleResponse(10L);

        when(repo.findBySubmissionId(100L)).thenReturn(Optional.of(entity));
        when(mapper.toResponse(entity)).thenReturn(resp);

        GradeResponse result = service.getBySubmissionId(100L);

        assertEquals(10L, result.getId());
        assertEquals(100L, result.getSubmissionId());

        verify(repo).findBySubmissionId(100L);
        verify(mapper).toResponse(entity);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 5) business logic: getBySubmissionId (not found)
    // -------------------------
    @Test
    void getBySubmissionId_shouldThrow_whenNotFound() {
        when(repo.findBySubmissionId(555L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getBySubmissionId(555L));
        assertEquals("Grade not found for submission", ex.getMessage());

        verify(repo).findBySubmissionId(555L);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 6) data retrieval: getAll
    // -------------------------
    @Test
    void getAll_shouldReturnMappedList() {
        Grade g1 = sampleEntity(1L);
        Grade g2 = sampleEntity(2L);

        when(repo.findAll()).thenReturn(List.of(g1, g2));
        when(mapper.toResponse(g1)).thenReturn(sampleResponse(1L));
        when(mapper.toResponse(g2)).thenReturn(sampleResponse(2L));

        List<GradeResponse> result = service.getAll();

        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals(2L, result.get(1).getId());

        verify(repo).findAll();
        verify(mapper).toResponse(g1);
        verify(mapper).toResponse(g2);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 7) data persistence + business logic: update (found)
    // -------------------------
    @Test
    void update_shouldUpdateSaveAndReturnResponse() {
        GradeRequest req = sampleRequest();
        Grade existing = sampleEntity(7L);
        Grade saved = sampleEntity(7L);
        GradeResponse resp = sampleResponse(7L);

        when(repo.findById(7L)).thenReturn(Optional.of(existing));
        when(repo.save(existing)).thenReturn(saved);
        when(mapper.toResponse(saved)).thenReturn(resp);

        GradeResponse result = service.update(7L, req);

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
        assertEquals("Grade not found", ex.getMessage());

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
        assertEquals("Grade not found", ex.getMessage());

        verify(repo).existsById(123L);
        verifyNoMoreInteractions(repo, mapper);
    }
}