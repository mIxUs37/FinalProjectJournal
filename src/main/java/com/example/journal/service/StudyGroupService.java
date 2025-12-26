package com.example.journal.service;

import com.example.journal.dto.request.StudyGroupRequest;
import com.example.journal.dto.response.StudyGroupResponse;

import java.util.List;

public interface StudyGroupService {
    StudyGroupResponse create(StudyGroupRequest request);
    StudyGroupResponse getById(Long id);
    List<StudyGroupResponse> getAll();
    StudyGroupResponse update(Long id, StudyGroupRequest request);
    void delete(Long id);

}
