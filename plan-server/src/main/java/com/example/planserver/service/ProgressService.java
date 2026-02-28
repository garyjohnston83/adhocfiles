package com.example.planserver.service;

import com.example.planserver.dto.DimensionType;
import com.example.planserver.dto.Status;
import com.example.planserver.dto.crud.ProgressUpdateRequest;
import com.example.planserver.entity.WorkItemEntity;
import com.example.planserver.entity.WorkItemProgressEntity;
import com.example.planserver.exception.NotFoundException;
import com.example.planserver.repository.WorkItemProgressRepository;
import com.example.planserver.repository.WorkItemRepository;
import com.example.planserver.service.PlanQueryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ProgressService {

    private static final Map<String, DimensionType> DIMENSION_TYPES =
        PlanQueryService.DIMENSIONS.stream()
            .collect(Collectors.toMap(
                com.example.planserver.dto.Dimension::key,
                com.example.planserver.dto.Dimension::type));

    private final WorkItemRepository workItemRepo;
    private final WorkItemProgressRepository progressRepo;

    public ProgressService(WorkItemRepository workItemRepo, WorkItemProgressRepository progressRepo) {
        this.workItemRepo = workItemRepo;
        this.progressRepo = progressRepo;
    }

    @Transactional
    public WorkItemProgressEntity upsertProgress(UUID workItemId, String dimensionKey,
                                                  ProgressUpdateRequest request) {
        DimensionType dimType = DIMENSION_TYPES.get(dimensionKey);
        if (dimType == null) {
            throw new IllegalArgumentException(
                "Unknown dimension key '" + dimensionKey + "'. Valid keys: "
                + String.join(", ", DIMENSION_TYPES.keySet()));
        }

        WorkItemEntity workItem = workItemRepo.findById(workItemId)
                .orElseThrow(() -> new NotFoundException("Work item not found: " + workItemId));

        validate(dimType, dimensionKey, request);

        WorkItemProgressEntity entity = progressRepo
                .findByWorkItemAndDimensionKey(workItem, dimensionKey)
                .orElseGet(() -> {
                    WorkItemProgressEntity e = new WorkItemProgressEntity();
                    e.setWorkItem(workItem);
                    e.setDimensionKey(dimensionKey);
                    return e;
                });

        if (dimType == DimensionType.STATUS) {
            entity.setStatus(request.status());
            entity.setDoneCount(null);
            entity.setTotalCount(null);
        } else {
            entity.setStatus(null);
            entity.setDoneCount(request.done());
            entity.setTotalCount(request.total());
        }
        entity.setLinkUrl(request.linkUrl());

        return progressRepo.save(entity);
    }

    private void validate(DimensionType dimType, String dimensionKey, ProgressUpdateRequest request) {
        if (dimType == DimensionType.STATUS) {
            if (request.status() == null) {
                throw new IllegalArgumentException(
                    "Field 'status' is required for STATUS dimension '" + dimensionKey + "'");
            }
        } else {
            // JIRA_COUNT
            if (request.done() == null || request.total() == null) {
                throw new IllegalArgumentException(
                    "Fields 'done' and 'total' are required for JIRA_COUNT dimension '" + dimensionKey + "'");
            }
            if (request.done() < 0) {
                throw new IllegalArgumentException("Field 'done' must be >= 0");
            }
            if (request.total() < 0) {
                throw new IllegalArgumentException("Field 'total' must be >= 0");
            }
            if (request.done() > request.total()) {
                throw new IllegalArgumentException(
                    "Field 'done' (" + request.done() + ") must be <= 'total' (" + request.total() + ")");
            }
        }
    }
}
