package com.example.planserver.dto.crud;

import java.time.Instant;
import java.util.UUID;

public record EpicResponse(
    UUID id,
    UUID businessAreaId,
    String name,
    String dueDate,
    String requirementsUrl,
    Instant createdAt,
    Instant updatedAt
) {}
