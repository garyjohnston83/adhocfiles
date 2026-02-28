package com.example.planserver.controller;

import com.example.planserver.dto.PlanResult;
import com.example.planserver.service.PlanService;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PlanController {

    private final PlanService planService;

    public PlanController(PlanService planService) {
        this.planService = planService;
    }

    @GetMapping("/plan")
    public ResponseEntity<PlanResult> getPlan() {
        return ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(planService.getPlan());
    }
}
