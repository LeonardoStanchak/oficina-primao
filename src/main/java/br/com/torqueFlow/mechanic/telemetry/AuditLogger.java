package br.com.torqueflow.mechanic.telemetry;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Map;

@Slf4j
@Component
public class AuditLogger {

    public void logEvent(String type, String message, Map<String, Object> context) {
        try {
            if (context != null) {
                context.forEach((k, v) -> MDC.put(k, String.valueOf(v)));
            }
            MDC.put("eventType", type);
            MDC.put("timestamp", Instant.now().toString());

            log.info("[Audit] {}", message);
        } finally {
            MDC.clear();
        }
    }

    public void logError(String message, Throwable error, Map<String, Object> context) {
        try {
            if (context != null) {
                context.forEach((k, v) -> MDC.put(k, String.valueOf(v)));
            }
            MDC.put("eventType", "ERROR");
            MDC.put("timestamp", Instant.now().toString());

            log.error("[AuditError] {}", message, error);
        } finally {
            MDC.clear();
        }
    }

    public void logBusiness(String message, Map<String, Object> context) {
        logEvent("BUSINESS", message, context);
    }
}
