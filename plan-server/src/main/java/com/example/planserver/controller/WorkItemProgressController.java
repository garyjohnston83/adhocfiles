package com.example.planserver.controller;

import com.example.planserver.dto.crud.ProgressUpdateRequest;
import com.example.planserver.service.ProgressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/work-items")
public class WorkItemProgressController {

    private final ProgressService service;

    public WorkItemProgressController(ProgressService service) {
        this.service = service;
    }

    @PutMapping("/{id}/progress/{dimensionKey}")
    public ResponseEntity<Map<String, Object>> upsertProgress(
            @PathVariable UUID id,
            @PathVariable String dimensionKey,
            @RequestBody ProgressUpdateRequest request) {

        var entity = service.upsertProgress(id, dimensionKey, request);

        // Return a lightweight confirmation payload
        return ResponseEntity.ok(Map.of(
            "workItemId", entity.getWorkItem().getId(),
            "dimensionKey", entity.getDimensionKey()
        ));
    }
}
