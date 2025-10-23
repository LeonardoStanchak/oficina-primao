package br.com.torqueFlow.mechanic.config;

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.ProcessEngine;
import org.camunda.bpm.engine.impl.cfg.AbstractProcessEnginePlugin;
import org.camunda.bpm.engine.impl.cfg.ProcessEngineConfigurationImpl;
import org.camunda.bpm.engine.impl.history.HistoryLevelFull;
import org.camunda.bpm.engine.impl.jobexecutor.DefaultJobExecutor;
import org.camunda.bpm.engine.impl.jobexecutor.JobExecutor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class CamundaConfig {

    @Bean
    public AbstractProcessEnginePlugin torqueFlowCamundaPlugin() {
        return new AbstractProcessEnginePlugin() {
            @Override
            public void preInit(ProcessEngineConfigurationImpl configuration) {

                configuration.setHistoryLevel(new HistoryLevelFull());


                JobExecutor jobExecutor = new DefaultJobExecutor();
                jobExecutor.setMaxJobsPerAcquisition(5);
                jobExecutor.setWaitTimeInMillis(1000);
                configuration.setJobExecutorActivate(true);
                configuration.setJobExecutor(jobExecutor);
                configuration.setJobExecutorDeploymentAware(true);


                configuration.setDefaultSerializationFormat("application/json");


                configuration.setFailedJobRetryTimeCycle("R3/PT5M");

                log.info(" [TorqueFlow] Camunda configurada: History FULL, retries e job executor customizados.");
            }

            @Override
            public void postProcessEngineBuild(ProcessEngine processEngine) {
                log.info(" Engine Camunda inicializada com sucesso: {}", processEngine.getName());
            }
        };
    }

}
