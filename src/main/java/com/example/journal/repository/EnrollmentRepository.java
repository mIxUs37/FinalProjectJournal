package com.example.journal.repository;

import com.example.journal.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findAllByCourseId(Long courseId);
    List<Enrollment> findAllByGroupId(Long groupId);
    List<Enrollment> findAllByStudentId(Long studentId);
}
