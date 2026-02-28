package com.example.planserver.dto;

import java.util.List;

public record PlanResult(
        String generatedAt,
        List<Dimension> dimensions,
        List<BusinessArea> businessAreas) {}
