package com.example.journal.service.impl;

import com.example.journal.dto.request.StudyGroupRequest;
import com.example.journal.dto.response.StudyGroupResponse;
import com.example.journal.entity.StudyGroup;
import com.example.journal.mapper.StudyGroupMapper;
import com.example.journal.repository.StudyGroupRepository;
import com.example.journal.service.StudyGroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudyGroupServiceImpl implements StudyGroupService {

    private final StudyGroupRepository studyGroupRepository;
    private final StudyGroupMapper studyGroupMapper;

    @Override
    public StudyGroupResponse create(StudyGroupRequest request) {
        StudyGroup g = studyGroupMapper.toEntity(request);
        StudyGroup saved = studyGroupRepository.save(g);
        return studyGroupMapper.toResponse(saved);
    }

    @Override
    public StudyGroupResponse getById(Long id) {
        StudyGroup g = studyGroupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("StudyGroup not found"));
        return studyGroupMapper.toResponse(g);
    }

    @Override
    public List<StudyGroupResponse> getAll() {
        return studyGroupRepository.findAll().stream()
                .map(studyGroupMapper::toResponse)
                .toList();
    }

    @Override
    public StudyGroupResponse update(Long id, StudyGroupRequest request) {
        StudyGroup g = studyGroupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("StudyGroup not found"));
        studyGroupMapper.updateEntity(g, request);
        StudyGroup saved = studyGroupRepository.save(g);
        return studyGroupMapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (!studyGroupRepository.existsById(id)) {
            throw new RuntimeException("StudyGroup not found");
        }
        studyGroupRepository.deleteById(id);
    }
}
