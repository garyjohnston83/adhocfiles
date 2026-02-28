package com.example.planserver.service;

import com.example.planserver.dto.PlanResult;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;

@Service
public class PlanService {

    private final PlanResult planResult;

    public PlanService(ObjectMapper objectMapper) throws IOException {
        ClassPathResource resource = new ClassPathResource("plan-mock.json");
        try (InputStream is = resource.getInputStream()) {
            this.planResult = objectMapper.readValue(is, PlanResult.class);
        }
    }

    public PlanResult getPlan() {
        return planResult;
    }
}
