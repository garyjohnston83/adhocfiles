package com.example.planserver.dto.crud;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record EpicRequest(
    @NotNull UUID businessAreaId,
    @NotBlank String name,
    String dueDate,
    String requirementsUrl
) {}
