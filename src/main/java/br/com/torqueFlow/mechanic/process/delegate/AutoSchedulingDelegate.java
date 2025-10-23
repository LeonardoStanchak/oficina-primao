package br.com.torqueFlow.mechanic.process.delegate;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Slf4j
@Component("autoSchedulingDelegate")
public class AutoSchedulingDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) {
        String vehicle = (String) execution.getVariable("vehicle");
        LocalDate scheduledDate = LocalDate.now().plus(3, ChronoUnit.DAYS);

        execution.setVariable("scheduledDate", scheduledDate.toString());

        log.info("📅 Agendamento automático realizado - veículo: {}, data: {}", vehicle, scheduledDate);
    }
}
