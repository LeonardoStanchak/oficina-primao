package br.com.torqueFlow.mechanic.telemetry;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class TelemetryService {

    private final MeterRegistry meterRegistry;

    public void countProcessStart(String processName) {
        Counter counter = meterRegistry.counter("camunda.process.start", "process", processName);
        counter.increment();
        log.debug("📈 [Telemetry] Processo iniciado: {}", processName);
    }

    public void countProcessEnd(String processName, boolean success) {
        Counter counter = meterRegistry.counter("camunda.process.end", "process", processName, "status", success ? "success" : "failed");
        counter.increment();
        log.debug("📉 [Telemetry] Processo encerrado: {}, status: {}", processName, success ? "SUCCESS" : "FAILED");
    }

    public void recordExecutionTime(String processName, long durationMs) {
        Timer timer = meterRegistry.timer("camunda.process.duration", "process", processName);
        timer.record(durationMs, java.util.concurrent.TimeUnit.MILLISECONDS);
        log.debug("⏱️ [Telemetry] Duração registrada - processo: {}, tempo: {}ms", processName, durationMs);
    }

    public void countError(String source, String reason) {
        Counter counter = meterRegistry.counter("camunda.errors", "source", source, "reason", reason);
        counter.increment();
        log.warn("⚠️ [Telemetry] Erro registrado - origem: {}, motivo: {}", source, reason);
    }
}
