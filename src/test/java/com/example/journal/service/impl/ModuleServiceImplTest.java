package com.example.journal.service.impl;

import com.example.journal.dto.request.ModuleRequest;
import com.example.journal.dto.response.ModuleResponse;
import com.example.journal.entity.Module;
import com.example.journal.mapper.ModuleMapper;
import com.example.journal.repository.ModuleRepository;
import com.example.journal.service.impl.ModuleServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ModuleServiceImplTest {

    private ModuleRepository repo;
    private ModuleMapper mapper;
    private ModuleServiceImpl service;

    @BeforeEach
    void setUp() {
        repo = mock(ModuleRepository.class);
        mapper = mock(ModuleMapper.class);
        service = new ModuleServiceImpl(repo, mapper);
    }

    private ModuleRequest sampleRequest() {
        ModuleRequest r = new ModuleRequest();
        r.setCourseId(10L);
        r.setTitle("Module 1");
        r.setOrderIndex(1);
        return r;
    }

    private Module sampleEntity(Long id) {
        Module m = new Module();
        m.setId(id);
        m.setCourseId(10L);
        m.setTitle("Module 1");
        m.setOrderIndex(1);
        return m;
    }

    private ModuleResponse sampleResponse(Long id) {
        ModuleResponse r = new ModuleResponse();
        r.setId(id);
        r.setCourseId(10L);
        r.setTitle("Module 1");
        r.setOrderIndex(1);
        return r;
    }

    // -------------------------
    // 1) data persistence: create
    // -------------------------
    @Test
    void create_shouldMapSaveAndReturnResponse() {
        ModuleRequest req = sampleRequest();
        Module entity = sampleEntity(null);
        Module saved = sampleEntity(1L);
        ModuleResponse resp = sampleResponse(1L);

        when(mapper.toEntity(req)).thenReturn(entity);
        when(repo.save(entity)).thenReturn(saved);
        when(mapper.toResponse(saved)).thenReturn(resp);

        ModuleResponse result = service.create(req);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(10L, result.getCourseId());
        assertEquals("Module 1", result.getTitle());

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
        Module entity = sampleEntity(5L);
        ModuleResponse resp = sampleResponse(5L);

        when(repo.findById(5L)).thenReturn(Optional.of(entity));
        when(mapper.toResponse(entity)).thenReturn(resp);

        ModuleResponse result = service.getById(5L);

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
        assertEquals("Module not found", ex.getMessage());

        verify(repo).findById(999L);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 4) data retrieval: getAll
    // -------------------------
    @Test
    void getAll_shouldReturnMappedList() {
        Module m1 = sampleEntity(1L);
        Module m2 = sampleEntity(2L);

        when(repo.findAll()).thenReturn(List.of(m1, m2));
        when(mapper.toResponse(m1)).thenReturn(sampleResponse(1L));
        when(mapper.toResponse(m2)).thenReturn(sampleResponse(2L));

        List<ModuleResponse> result = service.getAll();

        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals(2L, result.get(1).getId());

        verify(repo).findAll();
        verify(mapper).toResponse(m1);
        verify(mapper).toResponse(m2);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 5) data retrieval: getByCourseId
    // -------------------------
    @Test
    void getByCourseId_shouldReturnMappedList() {
        Module m1 = sampleEntity(1L);

        when(repo.findAllByCourseId(10L)).thenReturn(List.of(m1));
        when(mapper.toResponse(m1)).thenReturn(sampleResponse(1L));

        List<ModuleResponse> result = service.getByCourseId(10L);

        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getId());

        verify(repo).findAllByCourseId(10L);
        verify(mapper).toResponse(m1);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 6) data persistence + business logic: update (found)
    // -------------------------
    @Test
    void update_shouldUpdateSaveAndReturnResponse() {
        ModuleRequest req = sampleRequest();
        Module existing = sampleEntity(7L);
        Module saved = sampleEntity(7L);
        ModuleResponse resp = sampleResponse(7L);

        when(repo.findById(7L)).thenReturn(Optional.of(existing));
        when(repo.save(existing)).thenReturn(saved);
        when(mapper.toResponse(saved)).thenReturn(resp);

        ModuleResponse result = service.update(7L, req);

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
        assertEquals("Module not found", ex.getMessage());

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
        assertEquals("Module not found", ex.getMessage());

        verify(repo).existsById(123L);
        verifyNoMoreInteractions(repo, mapper);
    }
}
