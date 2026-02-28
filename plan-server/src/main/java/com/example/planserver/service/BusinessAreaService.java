package com.example.planserver.service;

import com.example.planserver.dto.crud.BusinessAreaRequest;
import com.example.planserver.dto.crud.BusinessAreaResponse;
import com.example.planserver.entity.BusinessAreaEntity;
import com.example.planserver.exception.ConflictException;
import com.example.planserver.exception.NotFoundException;
import com.example.planserver.repository.BusinessAreaRepository;
import com.example.planserver.repository.EpicRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class BusinessAreaService {

    private final BusinessAreaRepository businessAreaRepo;
    private final EpicRepository epicRepo;

    public BusinessAreaService(BusinessAreaRepository businessAreaRepo, EpicRepository epicRepo) {
        this.businessAreaRepo = businessAreaRepo;
        this.epicRepo = epicRepo;
    }

    @Transactional(readOnly = true)
    public List<BusinessAreaResponse> findAll() {
        return businessAreaRepo.findAllByOrderByNameAsc().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public BusinessAreaResponse create(BusinessAreaRequest request) {
        if (businessAreaRepo.existsByName(request.name())) {
            throw new ConflictException("Business area with name '" + request.name() + "' already exists");
        }
        BusinessAreaEntity entity = new BusinessAreaEntity();
        entity.setName(request.name());
        return toResponse(businessAreaRepo.save(entity));
    }

    @Transactional
    public BusinessAreaResponse update(UUID id, BusinessAreaRequest request) {
        BusinessAreaEntity entity = businessAreaRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Business area not found: " + id));

        if (!entity.getName().equals(request.name()) && businessAreaRepo.existsByName(request.name())) {
            throw new ConflictException("Business area with name '" + request.name() + "' already exists");
        }
        entity.setName(request.name());
        return toResponse(businessAreaRepo.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        BusinessAreaEntity entity = businessAreaRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Business area not found: " + id));

        if (epicRepo.countByBusinessAreaId(id) > 0) {
            throw new ConflictException("Cannot delete business area '" + entity.getName()
                    + "': it still contains epics. Delete or reassign epics first.");
        }
        businessAreaRepo.delete(entity);
    }

    private BusinessAreaResponse toResponse(BusinessAreaEntity entity) {
        return new BusinessAreaResponse(entity.getId(), entity.getName(),
                entity.getCreatedAt(), entity.getUpdatedAt());
    }
}
