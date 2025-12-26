package com.example.journal.service.impl;

import com.example.journal.dto.request.LessonRequest;
import com.example.journal.dto.response.LessonResponse;
import com.example.journal.entity.Lesson;
import com.example.journal.mapper.LessonMapper;
import com.example.journal.repository.LessonRepository;
import com.example.journal.service.impl.LessonServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LessonServiceImplTest {

    private LessonRepository repo;
    private LessonMapper mapper;
    private LessonServiceImpl service;

    @BeforeEach
    void setUp() {
        repo = mock(LessonRepository.class);
        mapper = mock(LessonMapper.class);
        service = new LessonServiceImpl(repo, mapper);
    }

    private LessonRequest sampleRequest() {
        LessonRequest r = new LessonRequest();
        r.setModuleId(10L);
        r.setTitle("Intro");
        r.setContent("content");
        r.setOrderIndex(1);
        return r;
    }

    private Lesson sampleEntity(Long id) {
        Lesson l = new Lesson();
        l.setId(id);
        l.setModuleId(10L);
        l.setTitle("Intro");
        l.setContent("content");
        l.setOrderIndex(1);
        return l;
    }

    private LessonResponse sampleResponse(Long id) {
        LessonResponse r = new LessonResponse();
        r.setId(id);
        r.setModuleId(10L);
        r.setTitle("Intro");
        r.setContent("content");
        r.setOrderIndex(1);
        return r;
    }

    // -------------------------
    // 1) data persistence: create
    // -------------------------
    @Test
    void create_shouldMapSaveAndReturnResponse() {
        LessonRequest req = sampleRequest();
        Lesson entity = sampleEntity(null);
        Lesson saved = sampleEntity(1L);
        LessonResponse resp = sampleResponse(1L);

        when(mapper.toEntity(req)).thenReturn(entity);
        when(repo.save(entity)).thenReturn(saved);
        when(mapper.toResponse(saved)).thenReturn(resp);

        LessonResponse result = service.create(req);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(10L, result.getModuleId());
        assertEquals("Intro", result.getTitle());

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
        Lesson entity = sampleEntity(5L);
        LessonResponse resp = sampleResponse(5L);

        when(repo.findById(5L)).thenReturn(Optional.of(entity));
        when(mapper.toResponse(entity)).thenReturn(resp);

        LessonResponse result = service.getById(5L);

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
        assertEquals("Lesson not found", ex.getMessage());

        verify(repo).findById(999L);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 4) data retrieval: getAll
    // -------------------------
    @Test
    void getAll_shouldReturnMappedList() {
        Lesson l1 = sampleEntity(1L);
        Lesson l2 = sampleEntity(2L);

        when(repo.findAll()).thenReturn(List.of(l1, l2));
        when(mapper.toResponse(l1)).thenReturn(sampleResponse(1L));
        when(mapper.toResponse(l2)).thenReturn(sampleResponse(2L));

        List<LessonResponse> result = service.getAll();

        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals(2L, result.get(1).getId());

        verify(repo).findAll();
        verify(mapper).toResponse(l1);
        verify(mapper).toResponse(l2);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 5) data retrieval: getByModuleId
    // -------------------------
    @Test
    void getByModuleId_shouldReturnMappedList() {
        Lesson l1 = sampleEntity(1L);

        when(repo.findAllByModuleId(10L)).thenReturn(List.of(l1));
        when(mapper.toResponse(l1)).thenReturn(sampleResponse(1L));

        List<LessonResponse> result = service.getByModuleId(10L);

        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getId());

        verify(repo).findAllByModuleId(10L);
        verify(mapper).toResponse(l1);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 6) data persistence + business logic: update (found)
    // -------------------------
    @Test
    void update_shouldUpdateSaveAndReturnResponse() {
        LessonRequest req = sampleRequest();
        Lesson existing = sampleEntity(7L);
        Lesson saved = sampleEntity(7L);
        LessonResponse resp = sampleResponse(7L);

        when(repo.findById(7L)).thenReturn(Optional.of(existing));
        when(repo.save(existing)).thenReturn(saved);
        when(mapper.toResponse(saved)).thenReturn(resp);

        LessonResponse result = service.update(7L, req);

        assertEquals(7L, result.getId());

        verify(repo).findById(7L);
        verify(mapper).updateEntity(existing, req);
        verify(repo).save(existing);
        verify(mapper).toResponse(saved);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 7) business logic: update (not found)
    // -------------------------
    @Test
    void update_shouldThrow_whenNotFound() {
        when(repo.findById(404L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.update(404L, sampleRequest()));
        assertEquals("Lesson not found", ex.getMessage());

        verify(repo).findById(404L);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 8) data persistence: delete (exists)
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
    // 9) business logic: delete (not found)
    // -------------------------
    @Test
    void delete_shouldThrow_whenNotFound() {
        when(repo.existsById(123L)).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.delete(123L));
        assertEquals("Lesson not found", ex.getMessage());

        verify(repo).existsById(123L);
        verifyNoMoreInteractions(repo, mapper);
    }
}
