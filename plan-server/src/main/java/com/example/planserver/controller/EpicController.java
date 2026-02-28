package com.example.planserver.controller;

import com.example.planserver.dto.crud.EpicRequest;
import com.example.planserver.dto.crud.EpicResponse;
import com.example.planserver.service.EpicService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/epics")
public class EpicController {

    private final EpicService service;

    public EpicController(EpicService service) {
        this.service = service;
    }

    @GetMapping
    public List<EpicResponse> getByBusinessArea(@RequestParam UUID businessAreaId) {
        return service.findByBusinessArea(businessAreaId);
    }

    @PostMapping
    public ResponseEntity<EpicResponse> create(@Valid @RequestBody EpicRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public EpicResponse update(@PathVariable UUID id, @Valid @RequestBody EpicRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
