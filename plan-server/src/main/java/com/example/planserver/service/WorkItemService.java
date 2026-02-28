package com.example.planserver.service;

import com.example.planserver.dto.crud.WorkItemRequest;
import com.example.planserver.dto.crud.WorkItemResponse;
import com.example.planserver.entity.EpicEntity;
import com.example.planserver.entity.WorkItemEntity;
import com.example.planserver.exception.NotFoundException;
import com.example.planserver.repository.EpicRepository;
import com.example.planserver.repository.WorkItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class WorkItemService {

    private final WorkItemRepository workItemRepo;
    private final EpicRepository epicRepo;

    public WorkItemService(WorkItemRepository workItemRepo, EpicRepository epicRepo) {
        this.workItemRepo = workItemRepo;
        this.epicRepo = epicRepo;
    }

    @Transactional(readOnly = true)
    public List<WorkItemResponse> findByEpic(UUID epicId) {
        epicRepo.findById(epicId)
                .orElseThrow(() -> new NotFoundException("Epic not found: " + epicId));
        return workItemRepo.findByEpicId(epicId).stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public WorkItemResponse create(WorkItemRequest request) {
        EpicEntity epic = epicRepo.findById(request.epicId())
                .orElseThrow(() -> new NotFoundException("Epic not found: " + request.epicId()));

        WorkItemEntity entity = new WorkItemEntity();
        entity.setEpic(epic);
        entity.setName(request.name());
        return toResponse(workItemRepo.save(entity));
    }

    @Transactional
    public WorkItemResponse update(UUID id, WorkItemRequest request) {
        WorkItemEntity entity = workItemRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Work item not found: " + id));

        EpicEntity epic = epicRepo.findById(request.epicId())
                .orElseThrow(() -> new NotFoundException("Epic not found: " + request.epicId()));

        entity.setEpic(epic);
        entity.setName(request.name());
        return toResponse(workItemRepo.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        WorkItemEntity entity = workItemRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Work item not found: " + id));
        // Progress records cascade-delete via orphanRemoval = true on the entity
        workItemRepo.delete(entity);
    }

    private WorkItemResponse toResponse(WorkItemEntity entity) {
        return new WorkItemResponse(
            entity.getId(),
            entity.getEpic().getId(),
            entity.getName(),
            entity.getCreatedAt(),
            entity.getUpdatedAt()
        );
    }
}
