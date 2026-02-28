package com.example.planserver.repository;

import com.example.planserver.entity.WorkItemEntity;
import com.example.planserver.entity.WorkItemProgressEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WorkItemProgressRepository extends JpaRepository<WorkItemProgressEntity, UUID> {

    List<WorkItemProgressEntity> findByWorkItem(WorkItemEntity workItem);

    Optional<WorkItemProgressEntity> findByWorkItemAndDimensionKey(WorkItemEntity workItem, String dimensionKey);

    void deleteByWorkItem(WorkItemEntity workItem);
}
