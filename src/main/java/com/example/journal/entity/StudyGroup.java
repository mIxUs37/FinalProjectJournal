package com.example.journal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "study_groups")
@Getter
@Setter
public class StudyGroup extends BaseEntity {

    @Column(name = "name", nullable = false, unique = true, length = 40)
    private String name; // например: SE-231

    @Column(name = "year", nullable = false)
    private Integer year; // 2025

    @Column(name = "faculty", length = 120)
    private String faculty; // Digital Engineering / IT

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;
}
