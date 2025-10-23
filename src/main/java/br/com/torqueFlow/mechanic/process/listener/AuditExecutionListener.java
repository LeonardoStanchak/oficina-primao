package br.com.torqueFlow.mechanic.process.listener;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Slf4j
@Component("auditExecutionListener")
public class AuditExecutionListener implements ExecutionListener {

    @Override
    public void notify(DelegateExecution execution) {
        try {
            // Define MDC (contexto de correlação)
            MDC.put("processInstanceId", execution.getProcessInstanceId());
            MDC.put("processDefinitionId", execution.getProcessDefinitionId());
            MDC.put("activityId", execution.getCurrentActivityId());
            MDC.put("activityName", execution.getCurrentActivityName());
            MDC.put("businessKey", execution.getProcessBusinessKey());

            String event = execution.getEventName();
            String activity = execution.getCurrentActivityName();

            log.info("🧾 [Audit] Evento: {}, Atividade: {}, Processo: {}, Instância: {}",
                    event, activity, execution.getProcessDefinitionId(), execution.getProcessInstanceId());
        } finally {
            // Sempre limpar o MDC após logar
            MDC.clear();
        }
    }
}
