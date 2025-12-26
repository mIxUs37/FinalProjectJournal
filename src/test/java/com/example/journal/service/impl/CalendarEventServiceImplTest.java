package com.example.journal.service.impl;

import com.example.journal.dto.request.CalendarEventRequest;
import com.example.journal.dto.response.CalendarEventResponse;
import com.example.journal.entity.CalendarEvent;
import com.example.journal.mapper.CalendarEventMapper;
import com.example.journal.repository.CalendarEventRepository;
import com.example.journal.service.impl.CalendarEventServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CalendarEventServiceImplTest {

    private CalendarEventRepository repo;
    private CalendarEventMapper mapper;
    private CalendarEventServiceImpl service;

    @BeforeEach
    void setUp() {
        repo = mock(CalendarEventRepository.class);
        mapper = mock(CalendarEventMapper.class);
        service = new CalendarEventServiceImpl(repo, mapper);
    }

    private CalendarEventRequest sampleRequest() {
        CalendarEventRequest r = new CalendarEventRequest();
        r.setCourseId(10L);
        r.setTitle("Midterm");
        r.setDescription("desc");
        r.setEventType("EXAM");
        r.setStartAt(LocalDateTime.of(2026, 1, 10, 10, 0));
        r.setEndAt(LocalDateTime.of(2026, 1, 10, 12, 0));
        r.setCreatedBy(777L);
        return r;
    }

    private CalendarEvent sampleEntity(Long id) {
        CalendarEvent e = new CalendarEvent();
        e.setId(id);
        e.setCourseId(10L);
        e.setTitle("Midterm");
        e.setDescription("desc");
        e.setEventType("EXAM");
        e.setStartAt(LocalDateTime.of(2026, 1, 10, 10, 0));
        e.setEndAt(LocalDateTime.of(2026, 1, 10, 12, 0));
        e.setCreatedBy(777L);
        return e;
    }

    private CalendarEventResponse sampleResponse(Long id) {
        CalendarEventResponse r = new CalendarEventResponse();
        r.setId(id);
        r.setCourseId(10L);
        r.setTitle("Midterm");
        r.setDescription("desc");
        r.setEventType("EXAM");
        r.setStartAt(LocalDateTime.of(2026, 1, 10, 10, 0));
        r.setEndAt(LocalDateTime.of(2026, 1, 10, 12, 0));
        r.setCreatedBy(777L);
        return r;
    }

    // -------------------------
    // 1) Data persistence: create
    // -------------------------
    @Test
    void create_shouldMapSaveAndReturnResponse() {
        CalendarEventRequest req = sampleRequest();
        CalendarEvent entity = sampleEntity(null);
        CalendarEvent saved = sampleEntity(1L);
        CalendarEventResponse resp = sampleResponse(1L);

        when(mapper.toEntity(req)).thenReturn(entity);
        when(repo.save(entity)).thenReturn(saved);
        when(mapper.toResponse(saved)).thenReturn(resp);

        CalendarEventResponse result = service.create(req);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Midterm", result.getTitle());

        verify(mapper).toEntity(req);
        verify(repo).save(entity);
        verify(mapper).toResponse(saved);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 2) Data retrieval: getById (found)
    // -------------------------
    @Test
    void getById_shouldReturnResponse_whenFound() {
        CalendarEvent entity = sampleEntity(5L);
        CalendarEventResponse resp = sampleResponse(5L);

        when(repo.findById(5L)).thenReturn(Optional.of(entity));
        when(mapper.toResponse(entity)).thenReturn(resp);

        CalendarEventResponse result = service.getById(5L);

        assertEquals(5L, result.getId());
        verify(repo).findById(5L);
        verify(mapper).toResponse(entity);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 3) Business logic: getById (not found throws)
    // -------------------------
    @Test
    void getById_shouldThrow_whenNotFound() {
        when(repo.findById(999L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.getById(999L));
        assertEquals("CalendarEvent not found", ex.getMessage());

        verify(repo).findById(999L);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 4) Data retrieval: getAll
    // -------------------------
    @Test
    void getAll_shouldReturnMappedList() {
        CalendarEvent e1 = sampleEntity(1L);
        CalendarEvent e2 = sampleEntity(2L);

        when(repo.findAll()).thenReturn(List.of(e1, e2));
        when(mapper.toResponse(e1)).thenReturn(sampleResponse(1L));
        when(mapper.toResponse(e2)).thenReturn(sampleResponse(2L));

        List<CalendarEventResponse> result = service.getAll();

        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).getId());
        assertEquals(2L, result.get(1).getId());

        verify(repo).findAll();
        verify(mapper).toResponse(e1);
        verify(mapper).toResponse(e2);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 5) Data retrieval: getByCourseId
    // -------------------------
    @Test
    void getByCourseId_shouldReturnMappedList() {
        CalendarEvent e1 = sampleEntity(1L);

        when(repo.findAllByCourseId(10L)).thenReturn(List.of(e1));
        when(mapper.toResponse(e1)).thenReturn(sampleResponse(1L));

        List<CalendarEventResponse> result = service.getByCourseId(10L);

        assertEquals(1, result.size());
        verify(repo).findAllByCourseId(10L);
        verify(mapper).toResponse(e1);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 6) Data retrieval: getByPeriod
    // -------------------------
    @Test
    void getByPeriod_shouldReturnMappedList() {
        LocalDateTime from = LocalDateTime.of(2026, 1, 1, 0, 0);
        LocalDateTime to = LocalDateTime.of(2026, 1, 31, 23, 59);

        CalendarEvent e1 = sampleEntity(1L);

        when(repo.findAllByStartAtBetween(from, to)).thenReturn(List.of(e1));
        when(mapper.toResponse(e1)).thenReturn(sampleResponse(1L));

        List<CalendarEventResponse> result = service.getByPeriod(from, to);

        assertEquals(1, result.size());
        verify(repo).findAllByStartAtBetween(from, to);
        verify(mapper).toResponse(e1);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 7) Data persistence + business logic: update
    // -------------------------
    @Test
    void update_shouldUpdateEntitySaveAndReturnResponse() {
        CalendarEventRequest req = sampleRequest();
        CalendarEvent existing = sampleEntity(7L);
        CalendarEvent saved = sampleEntity(7L);
        CalendarEventResponse resp = sampleResponse(7L);

        when(repo.findById(7L)).thenReturn(Optional.of(existing));
        // updateEntity: void — проверим что вызвали
        when(repo.save(existing)).thenReturn(saved);
        when(mapper.toResponse(saved)).thenReturn(resp);

        CalendarEventResponse result = service.update(7L, req);

        assertEquals(7L, result.getId());
        verify(repo).findById(7L);
        verify(mapper).updateEntity(existing, req);
        verify(repo).save(existing);
        verify(mapper).toResponse(saved);
        verifyNoMoreInteractions(repo, mapper);
    }

    @Test
    void update_shouldThrow_whenNotFound() {
        when(repo.findById(404L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.update(404L, sampleRequest()));
        assertEquals("CalendarEvent not found", ex.getMessage());

        verify(repo).findById(404L);
        verifyNoMoreInteractions(repo, mapper);
    }

    // -------------------------
    // 8) Data persistence + business logic: delete
    // -------------------------
    @Test
    void delete_shouldCallDeleteById_whenExists() {
        when(repo.existsById(3L)).thenReturn(true);

        service.delete(3L);

        verify(repo).existsById(3L);
        verify(repo).deleteById(3L);
        verifyNoMoreInteractions(repo, mapper);
    }

    @Test
    void delete_shouldThrow_whenNotFound() {
        when(repo.existsById(123L)).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.delete(123L));
        assertEquals("CalendarEvent not found", ex.getMessage());

        verify(repo).existsById(123L);
        verifyNoMoreInteractions(repo, mapper);
    }
}
