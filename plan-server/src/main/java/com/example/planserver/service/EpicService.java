package com.example.planserver.service;

import com.example.planserver.dto.crud.EpicRequest;
import com.example.planserver.dto.crud.EpicResponse;
import com.example.planserver.entity.BusinessAreaEntity;
import com.example.planserver.entity.EpicEntity;
import com.example.planserver.exception.ConflictException;
import com.example.planserver.exception.NotFoundException;
import com.example.planserver.repository.BusinessAreaRepository;
import com.example.planserver.repository.EpicRepository;
import com.example.planserver.repository.WorkItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class EpicService {

    private final EpicRepository epicRepo;
    private final BusinessAreaRepository businessAreaRepo;
    private final WorkItemRepository workItemRepo;

    public EpicService(EpicRepository epicRepo,
                       BusinessAreaRepository businessAreaRepo,
                       WorkItemRepository workItemRepo) {
        this.epicRepo = epicRepo;
        this.businessAreaRepo = businessAreaRepo;
        this.workItemRepo = workItemRepo;
    }

    @Transactional(readOnly = true)
    public List<EpicResponse> findByBusinessArea(UUID businessAreaId) {
        businessAreaRepo.findById(businessAreaId)
                .orElseThrow(() -> new NotFoundException("Business area not found: " + businessAreaId));
        return epicRepo.findByBusinessAreaId(businessAreaId).stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public EpicResponse create(EpicRequest request) {
        BusinessAreaEntity area = businessAreaRepo.findById(request.businessAreaId())
                .orElseThrow(() -> new NotFoundException("Business area not found: " + request.businessAreaId()));

        EpicEntity entity = new EpicEntity();
        entity.setBusinessArea(area);
        applyFields(entity, request);
        return toResponse(epicRepo.save(entity));
    }

    @Transactional
    public EpicResponse update(UUID id, EpicRequest request) {
        EpicEntity entity = epicRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Epic not found: " + id));

        BusinessAreaEntity area = businessAreaRepo.findById(request.businessAreaId())
                .orElseThrow(() -> new NotFoundException("Business area not found: " + request.businessAreaId()));

        entity.setBusinessArea(area);
        applyFields(entity, request);
        return toResponse(epicRepo.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        EpicEntity entity = epicRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Epic not found: " + id));

        if (workItemRepo.countByEpicId(id) > 0) {
            throw new ConflictException("Cannot delete epic '" + entity.getName()
                    + "': it still contains work items. Delete work items first.");
        }
        epicRepo.delete(entity);
    }

    private void applyFields(EpicEntity entity, EpicRequest request) {
        entity.setName(request.name());
        entity.setDueDate(request.dueDate() != null ? LocalDate.parse(request.dueDate()) : null);
        entity.setRequirementsUrl(request.requirementsUrl());
    }

    private EpicResponse toResponse(EpicEntity entity) {
        return new EpicResponse(
            entity.getId(),
            entity.getBusinessArea().getId(),
            entity.getName(),
            entity.getDueDate() != null ? entity.getDueDate().toString() : null,
            entity.getRequirementsUrl(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }
}
