package com.example.journal.service.impl;

import com.example.journal.dto.request.AssignmentRequest;
import com.example.journal.dto.response.AssignmentResponse;
import com.example.journal.entity.Assignment;
import com.example.journal.mapper.AssignmentMapper;
import com.example.journal.repository.AssignmentRepository;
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
class AssignmentServiceImplTest {

    @Mock
    private AssignmentRepository assignmentRepository;

    @Mock
    private AssignmentMapper assignmentMapper;

    @InjectMocks
    private AssignmentServiceImpl assignmentService;

    @Test
    void create_should_map_save_and_return_response() {
        // given
        AssignmentRequest request = new AssignmentRequest();
        request.setLessonId(10L);
        request.setTitle("HW 1");
        request.setDescription("desc");
        request.setDeadline(LocalDateTime.now().plusDays(1));
        request.setMaxScore(100);

        Assignment entity = new Assignment();
        entity.setLessonId(request.getLessonId());
        entity.setTitle(request.getTitle());
        entity.setDescription(request.getDescription());
        entity.setDeadline(request.getDeadline());
        entity.setMaxScore(request.getMaxScore());

        Assignment saved = new Assignment();
        saved.setLessonId(entity.getLessonId());
        saved.setTitle(entity.getTitle());
        saved.setDescription(entity.getDescription());
        saved.setDeadline(entity.getDeadline());
        saved.setMaxScore(entity.getMaxScore());

        AssignmentResponse response = new AssignmentResponse(); // если у тебя поля есть — можешь проставить
        // when
        when(assignmentMapper.toEntity(request)).thenReturn(entity);
        when(assignmentRepository.save(entity)).thenReturn(saved);
        when(assignmentMapper.toResponse(saved)).thenReturn(response);

        AssignmentResponse result = assignmentService.create(request);

        // then
        assertSame(response, result);
        verify(assignmentMapper).toEntity(request);
        verify(assignmentRepository).save(entity);
        verify(assignmentMapper).toResponse(saved);
        verifyNoMoreInteractions(assignmentRepository, assignmentMapper);
    }

    @Test
    void getById_should_return_response_when_found() {
        // given
        long id = 5L;
        Assignment entity = new Assignment();
        AssignmentResponse response = new AssignmentResponse();

        when(assignmentRepository.findById(id)).thenReturn(Optional.of(entity));
        when(assignmentMapper.toResponse(entity)).thenReturn(response);

        // when
        AssignmentResponse result = assignmentService.getById(id);

        // then
        assertSame(response, result);
        verify(assignmentRepository).findById(id);
        verify(assignmentMapper).toResponse(entity);
        verifyNoMoreInteractions(assignmentRepository, assignmentMapper);
    }

    @Test
    void getById_should_throw_when_not_found() {
        // given
        long id = 999L;
        when(assignmentRepository.findById(id)).thenReturn(Optional.empty());

        // when
        RuntimeException ex = assertThrows(RuntimeException.class, () -> assignmentService.getById(id));

        // then
        assertEquals("Assignment not found", ex.getMessage());
        verify(assignmentRepository).findById(id);
        verifyNoMoreInteractions(assignmentRepository, assignmentMapper);
    }

    @Test
    void getAll_should_map_list_to_responses() {
        // given
        Assignment a1 = new Assignment();
        Assignment a2 = new Assignment();
        AssignmentResponse r1 = new AssignmentResponse();
        AssignmentResponse r2 = new AssignmentResponse();

        when(assignmentRepository.findAll()).thenReturn(List.of(a1, a2));
        when(assignmentMapper.toResponse(a1)).thenReturn(r1);
        when(assignmentMapper.toResponse(a2)).thenReturn(r2);

        // when
        List<AssignmentResponse> result = assignmentService.getAll();

        // then
        assertEquals(2, result.size());
        assertSame(r1, result.get(0));
        assertSame(r2, result.get(1));

        verify(assignmentRepository).findAll();
        verify(assignmentMapper).toResponse(a1);
        verify(assignmentMapper).toResponse(a2);
        verifyNoMoreInteractions(assignmentRepository, assignmentMapper);
    }

    @Test
    void getByLessonId_should_map_list_to_responses() {
        // given
        long lessonId = 77L;
        Assignment a1 = new Assignment();
        Assignment a2 = new Assignment();
        AssignmentResponse r1 = new AssignmentResponse();
        AssignmentResponse r2 = new AssignmentResponse();

        when(assignmentRepository.findAllByLessonId(lessonId)).thenReturn(List.of(a1, a2));
        when(assignmentMapper.toResponse(a1)).thenReturn(r1);
        when(assignmentMapper.toResponse(a2)).thenReturn(r2);

        // when
        List<AssignmentResponse> result = assignmentService.getByLessonId(lessonId);

        // then
        assertEquals(2, result.size());
        verify(assignmentRepository).findAllByLessonId(lessonId);
        verify(assignmentMapper).toResponse(a1);
        verify(assignmentMapper).toResponse(a2);
        verifyNoMoreInteractions(assignmentRepository, assignmentMapper);
    }

    @Test
    void update_should_update_entity_save_and_return_response() {
        // given
        long id = 3L;

        AssignmentRequest request = new AssignmentRequest();
        request.setLessonId(1L);
        request.setTitle("Updated");
        request.setDescription("new");
        request.setDeadline(LocalDateTime.now().plusDays(2));
        request.setMaxScore(50);

        Assignment existing = new Assignment();
        Assignment saved = new Assignment();
        AssignmentResponse response = new AssignmentResponse();

        when(assignmentRepository.findById(id)).thenReturn(Optional.of(existing));
        when(assignmentRepository.save(existing)).thenReturn(saved);
        when(assignmentMapper.toResponse(saved)).thenReturn(response);

        // when
        AssignmentResponse result = assignmentService.update(id, request);

        // then
        assertSame(response, result);

        verify(assignmentRepository).findById(id);
        verify(assignmentMapper).updateEntity(existing, request);
        verify(assignmentRepository).save(existing);
        verify(assignmentMapper).toResponse(saved);
        verifyNoMoreInteractions(assignmentRepository, assignmentMapper);
    }

    @Test
    void update_should_throw_when_not_found() {
        // given
        long id = 404L;
        AssignmentRequest request = new AssignmentRequest();
        when(assignmentRepository.findById(id)).thenReturn(Optional.empty());

        // when
        RuntimeException ex = assertThrows(RuntimeException.class, () -> assignmentService.update(id, request));

        // then
        assertEquals("Assignment not found", ex.getMessage());
        verify(assignmentRepository).findById(id);
        verifyNoMoreInteractions(assignmentRepository, assignmentMapper);
    }

    @Test
    void delete_should_delete_when_exists() {
        // given
        long id = 10L;
        when(assignmentRepository.existsById(id)).thenReturn(true);

        // when
        assignmentService.delete(id);

        // then
        verify(assignmentRepository).existsById(id);
        verify(assignmentRepository).deleteById(id);
        verifyNoMoreInteractions(assignmentRepository, assignmentMapper);
    }

    @Test
    void delete_should_throw_when_not_found() {
        // given
        long id = 10L;
        when(assignmentRepository.existsById(id)).thenReturn(false);

        // when
        RuntimeException ex = assertThrows(RuntimeException.class, () -> assignmentService.delete(id));

        // then
        assertEquals("Assignment not found", ex.getMessage());
        verify(assignmentRepository).existsById(id);
        verifyNoMoreInteractions(assignmentRepository, assignmentMapper);
    }
}
