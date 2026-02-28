package com.example.planserver.repository;

import com.example.planserver.entity.BusinessAreaEntity;
import com.example.planserver.entity.EpicEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface EpicRepository extends JpaRepository<EpicEntity, UUID> {

    List<EpicEntity> findByBusinessAreaOrderByDueDateAscNameAsc(BusinessAreaEntity businessArea);

    List<EpicEntity> findByBusinessAreaId(UUID businessAreaId);

    long countByBusinessAreaId(UUID businessAreaId);
}
