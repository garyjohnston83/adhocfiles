package com.example.planserver.dto;

import java.util.List;

public record BusinessArea(String id, String name, List<Epic> epics) {}
