package br.com.torqueFlow.mechanic.process.delegate;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Slf4j
@Component("executionDelegate")
public class ExecutionDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) {
        String jobId = (String) execution.getVariable("jobId");
        String technician = "system-auto";

        log.info("⚙️ Iniciando execução do job de tuning (jobId: {}, técnico: {})", jobId, technician);

        try {
            Thread.sleep(2000); // Simula tempo de execução
            execution.setVariable("status", "SUCCESS");
            log.info("✅ Job {} executado com sucesso", jobId);
        } catch (InterruptedException e) {
            execution.setVariable("status", "FAILED");
            log.error("❌ Falha na execução do job {}: {}", jobId, e.getMessage(), e);
        }
    }
}
