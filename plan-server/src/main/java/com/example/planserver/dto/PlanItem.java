package com.example.planserver.dto;

import java.util.Map;

public record PlanItem(String id, String name, Map<String, Progress> progress) {}
