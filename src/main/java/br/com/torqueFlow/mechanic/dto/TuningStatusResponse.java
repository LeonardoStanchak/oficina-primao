package br.com.torqueFlow.mechanic.dto;

import java.time.Instant;
import java.util.Map;

public record TuningStatusResponse(
        String processInstanceId,
        String businessKey,
        String status,
        Instant startTime,
        Instant lastUpdate,
        Map<String, Object> variables
) { }
