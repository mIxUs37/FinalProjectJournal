package com.example.journal.service.impl;

import com.example.journal.dto.request.CalendarEventRequest;
import com.example.journal.dto.response.CalendarEventResponse;
import com.example.journal.entity.CalendarEvent;
import com.example.journal.mapper.CalendarEventMapper;
import com.example.journal.repository.CalendarEventRepository;
import com.example.journal.service.CalendarEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CalendarEventServiceImpl implements CalendarEventService {

    private final CalendarEventRepository calendarEventRepository;
    private final CalendarEventMapper calendarEventMapper;

    @Override
    public CalendarEventResponse create(CalendarEventRequest request) {
        CalendarEvent e = calendarEventMapper.toEntity(request);
        CalendarEvent saved = calendarEventRepository.save(e);
        return calendarEventMapper.toResponse(saved);
    }

    @Override
    public CalendarEventResponse getById(Long id) {
        CalendarEvent e = calendarEventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("CalendarEvent not found"));
        return calendarEventMapper.toResponse(e);
    }

    @Override
    public List<CalendarEventResponse> getAll() {
        return calendarEventRepository.findAll().stream()
                .map(calendarEventMapper::toResponse)
                .toList();
    }

    @Override
    public List<CalendarEventResponse> getByCourseId(Long courseId) {
        return calendarEventRepository.findAllByCourseId(courseId).stream()
                .map(calendarEventMapper::toResponse)
                .toList();
    }

    @Override
    public List<CalendarEventResponse> getByPeriod(LocalDateTime from, LocalDateTime to) {
        return calendarEventRepository.findAllByStartAtBetween(from, to).stream()
                .map(calendarEventMapper::toResponse)
                .toList();
    }

    @Override
    public CalendarEventResponse update(Long id, CalendarEventRequest request) {
        CalendarEvent e = calendarEventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("CalendarEvent not found"));
        calendarEventMapper.updateEntity(e, request);
        CalendarEvent saved = calendarEventRepository.save(e);
        return calendarEventMapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (!calendarEventRepository.existsById(id)) {
            throw new RuntimeException("CalendarEvent not found");
        }
        calendarEventRepository.deleteById(id);
    }
}
