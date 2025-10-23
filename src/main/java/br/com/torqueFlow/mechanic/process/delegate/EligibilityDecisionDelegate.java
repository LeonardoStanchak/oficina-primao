package br.com.torqueFlow.mechanic.process.delegate;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Slf4j
@Component("eligibilityDecisionDelegate")
public class EligibilityDecisionDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) {
        String vehicleType = (String) execution.getVariable("vehicleType");
        Integer year = (Integer) execution.getVariable("year");

        boolean eligible = year != null && year >= 2015 && !"diesel".equalsIgnoreCase(vehicleType);

        execution.setVariable("eligible", eligible);

        log.info("🔍 Elegibilidade avaliada - tipo: {}, ano: {}, elegível: {}", vehicleType, year, eligible);
    }
}
