package com.example.journal.service.impl;

import com.example.journal.dto.request.AnnouncementRequest;
import com.example.journal.dto.response.AnnouncementResponse;
import com.example.journal.entity.Announcement;
import com.example.journal.mapper.AnnouncementMapper;
import com.example.journal.repository.AnnouncementRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AnnouncementServiceImplTest {

    @Mock
    private AnnouncementRepository announcementRepository;

    @Mock
    private AnnouncementMapper announcementMapper;

    @InjectMocks
    private AnnouncementServiceImpl announcementService;

    private AnnouncementRequest sampleRequest() {
        AnnouncementRequest r = new AnnouncementRequest();
        r.setCourseId(1L);
        r.setAuthorId(2L);
        r.setTitle("Welcome");
        r.setMessage("Course has started");
        r.setIsPublished(true);
        return r;
    }

    private Announcement sampleEntity() {
        Announcement a = new Announcement();
        a.setCourseId(1L);
        a.setAuthorId(2L);
        a.setTitle("Welcome");
        a.setMessage("Course has started");
        a.setIsPublished(true);
        a.setCreatedAt(LocalDateTime.now());
        return a;
    }

    @Test
    void create_shouldMapSaveAndReturnResponse() {
        // 1) что пишем
        AnnouncementRequest req = sampleRequest();
        Announcement entity = sampleEntity();
        Announcement saved = sampleEntity();
        AnnouncementResponse resp = new AnnouncementResponse(); // если поля есть — можешь заполнить

        // 2) почему: сервис должен вызвать mapper -> repo.save -> mapper
        when(announcementMapper.toEntity(req)).thenReturn(entity);
        when(announcementRepository.save(entity)).thenReturn(saved);
        when(announcementMapper.toResponse(saved)).thenReturn(resp);

        // 3) для чего: проверяем цепочку и результат
        AnnouncementResponse result = announcementService.create(req);

        assertSame(resp, result);
        verify(announcementMapper, times(1)).toEntity(req);
        verify(announcementRepository, times(1)).save(entity);
        verify(announcementMapper, times(1)).toResponse(saved);
    }

    @Test
    void getById_shouldReturnResponse_whenFound() {
        Long id = 10L;
        Announcement a = sampleEntity();
        AnnouncementResponse resp = new AnnouncementResponse();

        when(announcementRepository.findById(id)).thenReturn(Optional.of(a));
        when(announcementMapper.toResponse(a)).thenReturn(resp);

        AnnouncementResponse result = announcementService.getById(id);

        assertSame(resp, result);
        verify(announcementRepository).findById(id);
        verify(announcementMapper).toResponse(a);
    }

    @Test
    void getById_shouldThrow_whenNotFound() {
        Long id = 10L;
        when(announcementRepository.findById(id)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> announcementService.getById(id));
        assertEquals("Announcement not found", ex.getMessage());
        verify(announcementRepository).findById(id);
        verifyNoInteractions(announcementMapper);
    }

    @Test
    void getAll_shouldMapAllEntitiesToResponses() {
        Announcement a1 = sampleEntity();
        Announcement a2 = sampleEntity();
        a2.setTitle("Second");

        AnnouncementResponse r1 = new AnnouncementResponse();
        AnnouncementResponse r2 = new AnnouncementResponse();

        when(announcementRepository.findAll()).thenReturn(List.of(a1, a2));
        when(announcementMapper.toResponse(a1)).thenReturn(r1);
        when(announcementMapper.toResponse(a2)).thenReturn(r2);

        List<AnnouncementResponse> result = announcementService.getAll();

        assertEquals(2, result.size());
        assertSame(r1, result.get(0));
        assertSame(r2, result.get(1));
        verify(announcementRepository).findAll();
        verify(announcementMapper).toResponse(a1);
        verify(announcementMapper).toResponse(a2);
    }

    @Test
    void getByCourseId_shouldCallRepoAndMap() {
        Long courseId = 1L;

        Announcement a1 = sampleEntity();
        Announcement a2 = sampleEntity();
        a2.setTitle("Second");

        AnnouncementResponse r1 = new AnnouncementResponse();
        AnnouncementResponse r2 = new AnnouncementResponse();

        when(announcementRepository.findAllByCourseId(courseId)).thenReturn(List.of(a1, a2));
        when(announcementMapper.toResponse(a1)).thenReturn(r1);
        when(announcementMapper.toResponse(a2)).thenReturn(r2);

        List<AnnouncementResponse> result = announcementService.getByCourseId(courseId);

        assertEquals(2, result.size());
        verify(announcementRepository).findAllByCourseId(courseId);
        verify(announcementMapper).toResponse(a1);
        verify(announcementMapper).toResponse(a2);
    }

    @Test
    void update_shouldFindUpdateSaveAndReturnResponse() {
        Long id = 7L;
        AnnouncementRequest req = sampleRequest();
        Announcement existing = sampleEntity();
        Announcement saved = sampleEntity();
        saved.setTitle("Updated");
        AnnouncementResponse resp = new AnnouncementResponse();

        when(announcementRepository.findById(id)).thenReturn(Optional.of(existing));
        // updateEntity — void, его просто проверяем что вызван
        when(announcementRepository.save(existing)).thenReturn(saved);
        when(announcementMapper.toResponse(saved)).thenReturn(resp);

        AnnouncementResponse result = announcementService.update(id, req);

        assertSame(resp, result);
        verify(announcementRepository).findById(id);
        verify(announcementMapper).updateEntity(existing, req);
        verify(announcementRepository).save(existing);
        verify(announcementMapper).toResponse(saved);
    }

    @Test
    void update_shouldThrow_whenNotFound() {
        Long id = 7L;
        AnnouncementRequest req = sampleRequest();

        when(announcementRepository.findById(id)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> announcementService.update(id, req));
        assertEquals("Announcement not found", ex.getMessage());

        verify(announcementRepository).findById(id);
        verifyNoInteractions(announcementMapper);
        verify(announcementRepository, never()).save(any());
    }

    @Test
    void delete_shouldDelete_whenExists() {
        Long id = 5L;
        when(announcementRepository.existsById(id)).thenReturn(true);

        announcementService.delete(id);

        verify(announcementRepository).existsById(id);
        verify(announcementRepository).deleteById(id);
    }

    @Test
    void delete_shouldThrow_whenNotFound() {
        Long id = 5L;
        when(announcementRepository.existsById(id)).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> announcementService.delete(id));
        assertEquals("Announcement not found", ex.getMessage());

        verify(announcementRepository).existsById(id);
        verify(announcementRepository, never()).deleteById(anyLong());
    }
}
