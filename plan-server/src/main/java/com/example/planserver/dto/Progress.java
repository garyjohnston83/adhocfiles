package com.example.planserver.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Represents one progress cell. STATUS dimensions populate {@code status};
 * JIRA_COUNT dimensions populate {@code done}, {@code total}, and {@code linkUrl}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Progress(Status status, Integer done, Integer total, String linkUrl) {}
