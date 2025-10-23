package br.com.torqueFlow.mechanic.process.listener;

import io.micrometer.core.instrument.MeterRegistry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component("telemetryListener")
@RequiredArgsConstructor
public class TelemetryListener implements ExecutionListener {

    private final MeterRegistry meterRegistry;

    @Override
    public void notify(DelegateExecution execution) {
        String eventName = execution.getEventName();
        String processName = execution.getProcessDefinitionId();
        String activity = execution.getCurrentActivityName();

        // Cria um contador dinâmico com tags contextuais
        meterRegistry
                .counter("camunda.execution.events",
                        "event", eventName,
                        "process", processName,
                        "activity", activity != null ? activity : "unknown")
                .increment();

        log.debug("📊 [Telemetry] Evento '{}' registrado para processo {} (activity: {})",
                eventName, processName, activity);
    }
}
