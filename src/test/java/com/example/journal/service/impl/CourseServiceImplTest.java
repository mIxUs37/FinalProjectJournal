package com.example.journal.service.impl;

import com.example.journal.dto.request.CourseRequest;
import com.example.journal.dto.response.CourseResponse;
import com.example.journal.entity.Course;
import com.example.journal.mapper.CourseMapper;
import com.example.journal.repository.CourseRepository;
import com.example.journal.service.impl.CourseServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CourseServiceImplTest {

    private CourseRepository repo;
    private CourseMapper mapper;
    private CourseServiceImpl service;

    @BeforeEach
    void setUp() {
        repo = mock(CourseRepository.class);
        mapper = mock(CourseMapper.class);
        service = new CourseServiceImpl(repo, mapper);
    }

    private CourseRequest sampleRequest() {
        CourseRequest r = new CourseRequest();
        r.setTitle("Java Core");
        r.setDescription("Basics");
        r.setTeacherId(777L);
        return r;
    }

    private Course sampleEntity(Long id) {
        Course c = new Course();
        c.setId(id);
        c.setTitle("Java Core");
        c.setDescription("Basics");
        c.setTeacherId(777L);
        c.setIsActive(true);
        // createdAt не обязателен для unit-теста
        return c;
    }

    private CourseResponse sampleResponse(Long id) {
        CourseResponse r = new CourseResponse();
        r.setId(id);
        r.setTitle("Java Core");
        r.setDescription("Basics");
        r.setTeacherId(777L);
        r.setIsActive(true);
        return r;
    }

    // -------------------------
    // 1) data persistence: create
    // -------------------------
    @Test
    void create_shouldMapSaveAndReturnResponse() {
        CourseRequest req = sampleRequest();
        Course entity = sampleEntity(null);
        Course saved = sampleEntity(1L);
        CourseResponse resp = sampleResponse(1L);

        when(mapper.toEntity(req)).thenReturn(entity);
        when(repo.save(entity)).thenReturn(saved);
        when(mapper.toResponse(saved)).thenReturn(resp);

        CourseResponse result = service.create(req);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Java Core", result.getTitle());
        assertEquals(777L, result.getTeacherId());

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
        Course entity = sampleEntity(5L);
        CourseResponse resp = sampleResponse(5L);

        when(repo.findById(5L)).thenReturn(Optional.of(entity));
        when(mapper.toResponse(entity)).thenReturn(resp);

        CourseResponse result = service.getById(5L);

        assertEquals(5L, result.getId());
        assertEquals("Java Core", result.getTitle());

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
        assertEquals("Course not found", ex.getMessage());

        verify(repo).findById(999L);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 4) data retrieval: getAll
    // -------------------------
    @Test
    void getAll_shouldReturnMappedList() {
        Course c1 = sampleEntity(1L);
        Course c2 = sampleEntity(2L);

        when(repo.findAll()).thenReturn(List.of(c1, c2));
        when(mapper.toResponse(c1)).thenReturn(sampleResponse(1L));
        when(mapper.toResponse(c2)).thenReturn(sampleResponse(2L));

        List<CourseResponse> result = service.getAll();

        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals(2L, result.get(1).getId());

        verify(repo).findAll();
        verify(mapper).toResponse(c1);
        verify(mapper).toResponse(c2);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 5) data persistence + business logic: update (found)
    // -------------------------
    @Test
    void update_shouldUpdateSaveAndReturnResponse() {
        CourseRequest req = sampleRequest();
        Course existing = sampleEntity(7L);
        Course saved = sampleEntity(7L);
        CourseResponse resp = sampleResponse(7L);

        when(repo.findById(7L)).thenReturn(Optional.of(existing));
        when(repo.save(existing)).thenReturn(saved);
        when(mapper.toResponse(saved)).thenReturn(resp);

        CourseResponse result = service.update(7L, req);

        assertEquals(7L, result.getId());

        verify(repo).findById(7L);
        verify(mapper).updateEntity(existing, req);
        verify(repo).save(existing);
        verify(mapper).toResponse(saved);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 6) business logic: update (not found)
    // -------------------------
    @Test
    void update_shouldThrow_whenNotFound() {
        when(repo.findById(404L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.update(404L, sampleRequest()));
        assertEquals("Course not found", ex.getMessage());

        verify(repo).findById(404L);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 7) data persistence: delete (exists)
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
    // 8) business logic: delete (not found)
    // -------------------------
    @Test
    void delete_shouldThrow_whenNotFound() {
        when(repo.existsById(123L)).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.delete(123L));
        assertEquals("Course not found", ex.getMessage());

        verify(repo).existsById(123L);
        verifyNoMoreInteractions(repo, mapper);
    }
}
