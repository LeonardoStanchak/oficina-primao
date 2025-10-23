package br.com.torqueFlow.mechanic.service;

import br.com.torqueFlow.mechanic.domain.entity.Vehicle;
import br.com.torqueFlow.mechanic.dto.TuningRequest;
import br.com.torqueFlow.mechanic.dto.TuningStatusResponse;
import br.com.torqueFlow.mechanic.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.HistoryService;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.history.HistoricProcessInstance;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class TuningService {

    private final VehicleRepository vehicleRepository;
    private final RuntimeService runtimeService;
    private final HistoryService historyService;

    /**
     * ID do processo BPMN (deve bater com o arquivo TorqueFlow_Main_Process.bpmn)
     */
    private static final String PROCESS_KEY = "TorqueFlow_Main_Process";

    /**
     * Inicia o processo Camunda e registra o veículo
     */
    @Transactional
    public ProcessInstance startTuningProcess(TuningRequest request) {
        // Cadastra ou atualiza o veículo
        var vehicle = vehicleRepository.findByVin(request.vin())
                .orElseGet(() -> vehicleRepository.save(Vehicle.builder()
                        .vin(request.vin())
                        .modelo(request.modelo())
                        .ano(request.ano())
                        .clienteId(request.clienteId())
                        .build()));

        // Monta as variáveis do processo
        Map<String, Object> vars = new HashMap<>();
        vars.put("vin", vehicle.getVin());
        vars.put("modelo", vehicle.getModelo());
        vars.put("year", vehicle.getAno());
        vars.put("clienteId", vehicle.getClienteId());
        vars.put("objetivoTuning", request.objetivoTuning());
        vars.put("vehicleType", "SPORT"); // mock inicial, poderia vir de VehicleType enum

        // Inicia processo no Camunda
        ProcessInstance instance = runtimeService.startProcessInstanceByKey(PROCESS_KEY, vehicle.getVin(), vars);

        log.info("🚀 Processo Camunda iniciado: VIN={} | ProcessInstanceId={} | BusinessKey={}",
                vehicle.getVin(), instance.getProcessInstanceId(), instance.getBusinessKey());

        return instance;
    }

    /**
     * Consulta o status atual (runtime ou histórico) do processo
     */
    @Transactional(readOnly = true)
    public TuningStatusResponse getStatus(String processInstanceId) {
        // Consulta instância em execução
        var instance = runtimeService.createProcessInstanceQuery()
                .processInstanceId(processInstanceId)
                .singleResult();

        if (instance != null) {
            // Processo ainda está ativo
            Map<String, Object> vars = runtimeService.getVariables(processInstanceId);
            return new TuningStatusResponse(
                    instance.getProcessInstanceId(),
                    instance.getBusinessKey(),
                    "RUNNING",
                    Instant.now(),
                    Instant.now(),
                    vars
            );
        }

        // Se não existe mais em runtime, busca no histórico (Camunda salva automaticamente)
        HistoricProcessInstance historic = historyService.createHistoricProcessInstanceQuery()
                .processInstanceId(processInstanceId)
                .singleResult();

        if (historic == null) {
            throw new IllegalArgumentException("Processo não encontrado: " + processInstanceId);
        }

        // Retorna status final
        return new TuningStatusResponse(
                historic.getId(),
                historic.getBusinessKey(),
                "COMPLETED",
                historic.getStartTime() != null ? historic.getStartTime().toInstant() : Instant.now(),
                historic.getEndTime() != null ? historic.getEndTime().toInstant() : Instant.now(),
                Map.of()
        );
    }
}
