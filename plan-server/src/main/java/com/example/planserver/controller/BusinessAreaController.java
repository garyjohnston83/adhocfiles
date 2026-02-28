package com.example.planserver.controller;

import com.example.planserver.dto.crud.BusinessAreaRequest;
import com.example.planserver.dto.crud.BusinessAreaResponse;
import com.example.planserver.service.BusinessAreaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/business-areas")
public class BusinessAreaController {

    private final BusinessAreaService service;

    public BusinessAreaController(BusinessAreaService service) {
        this.service = service;
    }

    @GetMapping
    public List<BusinessAreaResponse> getAll() {
        return service.findAll();
    }

    @PostMapping
    public ResponseEntity<BusinessAreaResponse> create(@Valid @RequestBody BusinessAreaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public BusinessAreaResponse update(@PathVariable UUID id,
                                       @Valid @RequestBody BusinessAreaRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
