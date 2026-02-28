package com.example.planserver.repository;

import com.example.planserver.entity.BusinessAreaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BusinessAreaRepository extends JpaRepository<BusinessAreaEntity, UUID> {

    List<BusinessAreaEntity> findAllByOrderByNameAsc();

    Optional<BusinessAreaEntity> findByName(String name);

    boolean existsByName(String name);
}
