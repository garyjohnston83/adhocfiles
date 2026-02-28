package com.example.planserver.dto.crud;

import java.time.Instant;
import java.util.UUID;

public record BusinessAreaResponse(UUID id, String name, Instant createdAt, Instant updatedAt) {}
