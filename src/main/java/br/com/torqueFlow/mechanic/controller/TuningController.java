package br.com.torqueFlow.mechanic.controller;


import br.com.torqueFlow.mechanic.dto.TuningRequest;
import br.com.torqueFlow.mechanic.dto.TuningStatusResponse;
import br.com.torqueFlow.mechanic.service.TuningService;
import lombok.RequiredArgsConstructor;
import org.camunda.bpm.engine.RuntimeService;
import org.camunda.bpm.engine.TaskService;
import org.camunda.bpm.engine.runtime.ProcessInstance;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/tunings")
@RequiredArgsConstructor
public class TuningController {

    private final RuntimeService runtimeService;
    private final TaskService taskService;
    private final TuningService tuningService;

    @PostMapping("/start")
    public ResponseEntity<Map<String, Object>> startTuning(@RequestBody TuningRequest request) {
        ProcessInstance instance = tuningService.startTuningProcess(request);
        return ResponseEntity.ok(Map.of(
                "processInstanceId", instance.getProcessInstanceId(),
                "businessKey", instance.getBusinessKey(),
                "status", "STARTED"
        ));
    }

    /**
     * Consulta o status atual do processo de tuning.
     */
    @GetMapping("/{processInstanceId}")
    public ResponseEntity<TuningStatusResponse> getStatus(@PathVariable String processInstanceId) {
        return ResponseEntity.ok(tuningService.getStatus(processInstanceId));
    }

    /**
     * Aprova manualmente uma User Task (ex.: revisão técnica).
     */
    @PostMapping("/{taskId}/approve")
    public ResponseEntity<Map<String, Object>> approveTask(@PathVariable String taskId, @RequestBody Map<String, Object> vars) {
        taskService.complete(taskId, vars);
        return ResponseEntity.ok(Map.of("taskId", taskId, "status", "APPROVED"));
    }
}
