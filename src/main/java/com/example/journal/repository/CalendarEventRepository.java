package com.example.journal.repository;

import com.example.journal.entity.CalendarEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface CalendarEventRepository extends JpaRepository<CalendarEvent, Long> {
    List<CalendarEvent> findAllByCourseId(Long courseId);
    List<CalendarEvent> findAllByStartAtBetween(LocalDateTime from, LocalDateTime to);
}
