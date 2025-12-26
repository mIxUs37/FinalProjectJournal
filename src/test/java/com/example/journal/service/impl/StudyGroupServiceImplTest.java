package com.example.journal.service.impl;

import com.example.journal.dto.request.StudyGroupRequest;
import com.example.journal.dto.response.StudyGroupResponse;
import com.example.journal.entity.StudyGroup;
import com.example.journal.mapper.StudyGroupMapper;
import com.example.journal.repository.StudyGroupRepository;
import com.example.journal.service.impl.StudyGroupServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StudyGroupServiceImplTest {

    private StudyGroupRepository repo;
    private StudyGroupMapper mapper;
    private StudyGroupServiceImpl service;

    @BeforeEach
    void setUp() {
        repo = mock(StudyGroupRepository.class);
        mapper = mock(StudyGroupMapper.class);
        service = new StudyGroupServiceImpl(repo, mapper);
    }

    private StudyGroupRequest sampleRequest() {
        StudyGroupRequest r = new StudyGroupRequest();
        r.setName("SE-231");
        r.setYear(2025);
        r.setFaculty("Digital Engineering");
        return r;
    }

    private StudyGroup sampleEntity(Long id) {
        StudyGroup g = new StudyGroup();
        g.setId(id);
        g.setName("SE-231");
        g.setYear(2025);
        g.setFaculty("Digital Engineering");
        g.setIsActive(true);
        return g;
    }

    private StudyGroupResponse sampleResponse(Long id) {
        StudyGroupResponse r = new StudyGroupResponse();
        r.setId(id);
        r.setName("SE-231");
        r.setYear(2025);
        r.setFaculty("Digital Engineering");
        r.setIsActive(true);
        return r;
    }

    // 1) data persistence: create
    @Test
    void create_shouldMapSaveAndReturnResponse() {
        StudyGroupRequest req = sampleRequest();
        StudyGroup entity = sampleEntity(null);
        StudyGroup saved = sampleEntity(1L);
        StudyGroupResponse resp = sampleResponse(1L);

        when(mapper.toEntity(req)).thenReturn(entity);
        when(repo.save(entity)).thenReturn(saved);
        when(mapper.toResponse(saved)).thenReturn(resp);

        StudyGroupResponse result = service.create(req);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("SE-231", result.getName());
        assertEquals(2025, result.getYear());

        verify(mapper).toEntity(req);
        verify(repo).save(entity);
        verify(mapper).toResponse(saved);
        verifyNoMoreInteractions(repo, mapper);
    }

    // 2) data retrieval: getById (found)
    @Test
    void getById_shouldReturnResponse_whenFound() {
        StudyGroup entity = sampleEntity(5L);
        StudyGroupResponse resp = sampleResponse(5L);

        when(repo.findById(5L)).thenReturn(Optional.of(entity));
        when(mapper.toResponse(entity)).thenReturn(resp);

        StudyGroupResponse result = service.getById(5L);

        assertEquals(5L, result.getId());
        verify(repo).findById(5L);
        verify(mapper).toResponse(entity);
        verifyNoMoreInteractions(repo, mapper);
    }

    // 3) business logic: getById (not found)
    @Test
    void getById_shouldThrow_whenNotFound() {
        when(repo.findById(999L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getById(999L));
        assertEquals("StudyGroup not found", ex.getMessage());

        verify(repo).findById(999L);
        verifyNoMoreInteractions(repo, mapper);
    }

    // 4) data retrieval: getAll
    @Test
    void getAll_shouldReturnMappedList() {
        StudyGroup g1 = sampleEntity(1L);
        StudyGroup g2 = sampleEntity(2L);

        when(repo.findAll()).thenReturn(List.of(g1, g2));
        when(mapper.toResponse(g1)).thenReturn(sampleResponse(1L));
        when(mapper.toResponse(g2)).thenReturn(sampleResponse(2L));

        List<StudyGroupResponse> result = service.getAll();

        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals(2L, result.get(1).getId());

        verify(repo).findAll();
        verify(mapper).toResponse(g1);
        verify(mapper).toResponse(g2);
        verifyNoMoreInteractions(repo, mapper);
    }

    // 5) data persistence + business logic: update (found)
    @Test
    void update_shouldUpdateSaveAndReturnResponse() {
        StudyGroupRequest req = sampleRequest();
        StudyGroup existing = sampleEntity(7L);
        StudyGroup saved = sampleEntity(7L);
        StudyGroupResponse resp = sampleResponse(7L);

        when(repo.findById(7L)).thenReturn(Optional.of(existing));
        when(repo.save(existing)).thenReturn(saved);
        when(mapper.toResponse(saved)).thenReturn(resp);

        StudyGroupResponse result = service.update(7L, req);

        assertEquals(7L, result.getId());

        verify(repo).findById(7L);
        verify(mapper).updateEntity(existing, req);
        verify(repo).save(existing);
        verify(mapper).toResponse(saved);
        verifyNoMoreInteractions(repo, mapper);
    }

    // 6) business logic: update (not found)
    @Test
    void update_shouldThrow_whenNotFound() {
        when(repo.findById(404L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.update(404L, sampleRequest()));
        assertEquals("StudyGroup not found", ex.getMessage());

        verify(repo).findById(404L);
        verifyNoMoreInteractions(repo, mapper);
    }

    // 7) data persistence: delete (exists)
    @Test
    void delete_shouldCallDeleteById_whenExists() {
        when(repo.existsById(3L)).thenReturn(true);

        service.delete(3L);

        verify(repo).existsById(3L);
        verify(repo).deleteById(3L);
        verifyNoMoreInteractions(repo, mapper);
    }

    // 8) business logic: delete (not found)
    @Test
    void delete_shouldThrow_whenNotFound() {
        when(repo.existsById(123L)).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.delete(123L));
        assertEquals("StudyGroup not found", ex.getMessage());

        verify(repo).existsById(123L);
        verifyNoMoreInteractions(repo, mapper);
    }
}