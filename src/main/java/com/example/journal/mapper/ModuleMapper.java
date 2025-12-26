package com.example.journal.mapper;

import com.example.journal.dto.request.ModuleRequest;
import com.example.journal.dto.response.ModuleResponse;
import com.example.journal.entity.Module;
import org.springframework.stereotype.Component;

@Component
public class ModuleMapper {

    public Module toEntity(ModuleRequest request) {
        Module m = new Module();
        m.setCourseId(request.getCourseId());
        m.setTitle(request.getTitle());
        m.setOrderIndex(request.getOrderIndex());
        return m;
    }

    public ModuleResponse toResponse(Module entity) {
        ModuleResponse r = new ModuleResponse();
        r.setId(entity.getId());
        r.setCourseId(entity.getCourseId());
        r.setTitle(entity.getTitle());
        r.setOrderIndex(entity.getOrderIndex());
        return r;
    }

    public void updateEntity(Module entity, ModuleRequest request) {
        entity.setCourseId(request.getCourseId());
        entity.setTitle(request.getTitle());
        entity.setOrderIndex(request.getOrderIndex());
    }
}
