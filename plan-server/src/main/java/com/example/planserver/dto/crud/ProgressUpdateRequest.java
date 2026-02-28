package com.example.planserver.dto.crud;

import com.example.planserver.dto.Status;

public record ProgressUpdateRequest(
    Status status,
    String linkUrl,
    Integer done,
    Integer total
) {}
