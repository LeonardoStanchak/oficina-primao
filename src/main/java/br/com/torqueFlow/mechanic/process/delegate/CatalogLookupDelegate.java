package br.com.torqueFlow.mechanic.process.delegate;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Slf4j
@Component("catalogLookupDelegate")
public class CatalogLookupDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) {
        String vin = (String) execution.getVariable("vin");
        log.info(" Consultando catálogo de tuning para VIN {}", vin);

        execution.setVariable("catalogData", "{\"ecuVersion\":\"1.3.5\",\"compatibility\":\"OK\"}");
    }
}
