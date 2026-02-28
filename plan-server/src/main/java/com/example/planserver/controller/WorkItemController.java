package com.example.planserver.controller;

import com.example.planserver.dto.crud.WorkItemRequest;
import com.example.planserver.dto.crud.WorkItemResponse;
import com.example.planserver.service.WorkItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/work-items")
public class WorkItemController {

    private final WorkItemService service;

    public WorkItemController(WorkItemService service) {
        this.service = service;
    }

    @GetMapping
    public List<WorkItemResponse> getByEpic(@RequestParam UUID epicId) {
        return service.findByEpic(epicId);
    }

    @PostMapping
    public ResponseEntity<WorkItemResponse> create(@Valid @RequestBody WorkItemRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public WorkItemResponse update(@PathVariable UUID id, @Valid @RequestBody WorkItemRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
