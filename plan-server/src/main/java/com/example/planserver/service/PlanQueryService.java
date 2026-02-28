package com.example.planserver.service;

import com.example.planserver.dto.*;
import com.example.planserver.entity.BusinessAreaEntity;
import com.example.planserver.entity.EpicEntity;
import com.example.planserver.entity.WorkItemEntity;
import com.example.planserver.entity.WorkItemProgressEntity;
import com.example.planserver.repository.BusinessAreaRepository;
import com.example.planserver.repository.EpicRepository;
import com.example.planserver.repository.WorkItemProgressRepository;
import com.example.planserver.repository.WorkItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class PlanQueryService {

    static final List<Dimension> DIMENSIONS = List.of(
        new Dimension("ui_prototype",  DimensionType.STATUS),
        new Dimension("api_spec",      DimensionType.STATUS),
        new Dimension("ui_dev",        DimensionType.STATUS),
        new Dimension("ui_jiras",      DimensionType.JIRA_COUNT),
        new Dimension("service_dev",   DimensionType.STATUS),
        new Dimension("service_jiras", DimensionType.JIRA_COUNT)
    );

    private final BusinessAreaRepository businessAreaRepo;
    private final EpicRepository epicRepo;
    private final WorkItemRepository workItemRepo;
    private final WorkItemProgressRepository progressRepo;

    public PlanQueryService(BusinessAreaRepository businessAreaRepo,
                            EpicRepository epicRepo,
                            WorkItemRepository workItemRepo,
                            WorkItemProgressRepository progressRepo) {
        this.businessAreaRepo = businessAreaRepo;
        this.epicRepo = epicRepo;
        this.workItemRepo = workItemRepo;
        this.progressRepo = progressRepo;
    }

    public PlanResult getPlan() {
        List<BusinessAreaEntity> areas = businessAreaRepo.findAllByOrderByNameAsc();

        List<BusinessArea> areaDtos = areas.stream()
                .map(this::toBusinessAreaDto)
                .toList();

        return new PlanResult(Instant.now().toString(), DIMENSIONS, areaDtos);
    }

    private BusinessArea toBusinessAreaDto(BusinessAreaEntity area) {
        List<EpicEntity> epics = epicRepo.findByBusinessAreaOrderByDueDateAscNameAsc(area);

        List<Epic> epicDtos = epics.stream()
                .map(this::toEpicDto)
                .toList();

        return new BusinessArea(area.getId().toString(), area.getName(), epicDtos);
    }

    private Epic toEpicDto(EpicEntity epic) {
        List<WorkItemEntity> items = workItemRepo.findByEpicOrderByNameAsc(epic);

        List<PlanItem> itemDtos = items.stream()
                .map(this::toPlanItemDto)
                .toList();

        return new Epic(
            epic.getId().toString(),
            epic.getName(),
            epic.getDueDate() != null ? epic.getDueDate().toString() : null,
            epic.getRequirementsUrl(),
            itemDtos
        );
    }

    private PlanItem toPlanItemDto(WorkItemEntity item) {
        Map<String, WorkItemProgressEntity> progressByDim = progressRepo.findByWorkItem(item)
                .stream()
                .collect(Collectors.toMap(WorkItemProgressEntity::getDimensionKey, Function.identity()));

        Map<String, Progress> progress = new LinkedHashMap<>();
        for (Dimension dim : DIMENSIONS) {
            WorkItemProgressEntity p = progressByDim.get(dim.key());
            progress.put(dim.key(), toProgressDto(dim, p));
        }

        return new PlanItem(item.getId().toString(), item.getName(), progress);
    }

    private Progress toProgressDto(Dimension dim, WorkItemProgressEntity entity) {
        if (entity == null) {
            // Default when no progress row exists
            return dim.type() == DimensionType.JIRA_COUNT
                    ? new Progress(null, null, null, null)
                    : new Progress(Status.NOT_STARTED, null, null, null);
        }
        if (dim.type() == DimensionType.JIRA_COUNT) {
            return new Progress(null, entity.getDoneCount(), entity.getTotalCount(), entity.getLinkUrl());
        }
        return new Progress(entity.getStatus(), null, null, entity.getLinkUrl());
    }
}
