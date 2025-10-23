package br.com.torqueFlow.mechanic.process.listener;

import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.ExecutionListener;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Component
public class CamundaMdcListener implements ExecutionListener {

    @Override
    public void notify(DelegateExecution execution) {
        MDC.put("processInstanceId", execution.getProcessInstanceId());
        MDC.put("businessKey", execution.getProcessBusinessKey());
    }
}
