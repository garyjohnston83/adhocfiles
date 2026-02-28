package com.example.planserver.dto.crud;

import java.time.Instant;
import java.util.UUID;

public record WorkItemResponse(UUID id, UUID epicId, String name, Instant createdAt, Instant updatedAt) {}
