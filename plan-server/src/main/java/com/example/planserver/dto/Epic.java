package com.example.planserver.dto;

import java.util.List;

public record Epic(
        String id,
        String name,
        String dueDate,
        String requirementsUrl,
        List<PlanItem> items) {}
