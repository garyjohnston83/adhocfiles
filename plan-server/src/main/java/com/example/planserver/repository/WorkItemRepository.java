package com.example.planserver.repository;

import com.example.planserver.entity.EpicEntity;
import com.example.planserver.entity.WorkItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WorkItemRepository extends JpaRepository<WorkItemEntity, UUID> {

    List<WorkItemEntity> findByEpicOrderByNameAsc(EpicEntity epic);

    List<WorkItemEntity> findByEpicId(UUID epicId);

    long countByEpicId(UUID epicId);
}
