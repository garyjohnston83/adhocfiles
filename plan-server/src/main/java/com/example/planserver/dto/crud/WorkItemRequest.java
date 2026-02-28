package com.example.planserver.dto.crud;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record WorkItemRequest(
    @NotNull UUID epicId,
    @NotBlank String name
) {}
