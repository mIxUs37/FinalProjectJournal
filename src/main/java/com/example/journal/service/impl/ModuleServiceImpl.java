package com.example.journal.service.impl;

import com.example.journal.dto.request.ModuleRequest;
import com.example.journal.dto.response.ModuleResponse;
import com.example.journal.entity.Module;
import com.example.journal.mapper.ModuleMapper;
import com.example.journal.repository.ModuleRepository;
import com.example.journal.service.ModuleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModuleServiceImpl implements ModuleService {

    private final ModuleRepository moduleRepository;
    private final ModuleMapper moduleMapper;

    @Override
    public ModuleResponse create(ModuleRequest request) {
        // бизнес-правило (минимум): courseId должен существовать
        // пока пропустим, позже сделаем проверку через CourseRepository
        Module m = moduleMapper.toEntity(request);
        Module saved = moduleRepository.save(m);
        return moduleMapper.toResponse(saved);
    }

    @Override
    public ModuleResponse getById(Long id) {
        Module m = moduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Module not found"));
        return moduleMapper.toResponse(m);
    }

    @Override
    public List<ModuleResponse> getAll() {
        return moduleRepository.findAll().stream()
                .map(moduleMapper::toResponse)
                .toList();
    }

    @Override
    public List<ModuleResponse> getByCourseId(Long courseId) {
        return moduleRepository.findAllByCourseId(courseId).stream()
                .map(moduleMapper::toResponse)
                .toList();
    }

    @Override
    public ModuleResponse update(Long id, ModuleRequest request) {
        Module m = moduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Module not found"));
        moduleMapper.updateEntity(m, request);
        Module saved = moduleRepository.save(m);
        return moduleMapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (!moduleRepository.existsById(id)) {
            throw new RuntimeException("Module not found");
        }
        moduleRepository.deleteById(id);
    }
}
