# 🧰 TorqueFlow Mechanic

**TorqueFlow Mechanic** é uma plataforma de orquestração e automação de processos de tuning e modificações veiculares, construída com **Java 17**, **Spring Boot 3.5** e **Camunda BPM 7.21**.  
A aplicação adota **Clean Architecture**, **observabilidade corporativa (MDC, Micrometer, Logback JSON)** e **containerização Docker**, simulando o ecossistema real de uma oficina de alta performance digitalizada.

---

## ⚙️ Visão Técnica

| Camada | Função | Tecnologias |
|---------|--------|--------------|
| **API Layer** | Exposição REST (start, status, approve) | Spring Boot Web, Validation |
| **Process Layer** | Orquestração de fluxos BPMN/DMN | Camunda BPM 7.21 |
| **Domain Layer** | Modelagem veicular e jobs de tuning | JPA, Hibernate |
| **Telemetry Layer** | Observabilidade e auditoria | Logback + MDC + Micrometer |
| **Infra Layer** | Configuração e provisionamento | Flyway, Docker, OpenAPI |

Execução Local (sem Docker)
Pré-requisitos

Java 17+

Maven 3.9+

Comando
./mvnw spring-boot:run -Dspring-boot.run.profiles=local

Acessos
Recurso	URL
Swagger UI	http://localhost:8080/swagger-ui.html

Camunda Cockpit	http://localhost:8080/app/cockpit

Métricas Prometheus	http://localhost:8080/actuator/prometheus
🐳 Execução com Docker Compose
docker-compose up --build

Serviço	Porta	Descrição
mechanic	8080	API + Camunda
postgres	5432	Banco PostgreSQL persistente
🔁 Fluxo BPMN Executável

1️⃣ Elegibilidade
O delegate EligibilityDecisionDelegate valida tipo e ano do veículo via DMN.
2️⃣ Agendamento Automático
AutoSchedulingDelegate define data de execução e cria o job.
3️⃣ Aprovação Manual
Task humana aprovada via endpoint /approve.
4️⃣ Execução Técnica
ExecutionDelegate simula o tuning e reporta sucesso/falha.
5️⃣ Telemetria e Auditoria
Listeners (TelemetryListener, AuditExecutionListener) capturam métricas e logs estruturados.

📡 Endpoints REST
▶️ Iniciar um processo de tuning

POST /api/tunings/start

{
"vin": "9BWZZZ377VT004251",
"modelo": "Golf GTI",
"ano": 2019,
"clienteId": "C1234",
"objetivoTuning": "Stage 2 ECU Remap"
}


Resposta

{
"processInstanceId": "a7b12f3c-45d9-11ef-9fbc-0242ac120002",
"businessKey": "9BWZZZ377VT004251",
"status": "STARTED"
}

📊 Consultar status

GET /api/tunings/{processInstanceId}

{
"processInstanceId": "a7b12f3c-45d9-11ef-9fbc-0242ac120002",
"businessKey": "9BWZZZ377VT004251",
"status": "RUNNING",
"variables": {
"vehicleType": "SPORT",
"status": "SUCCESS"
}
}

✅ Aprovar user task

POST /api/tunings/{taskId}/approve

{
"approvedBy": "technician_lead",
"comments": "Ajuste validado e liberado."
}

📊 Telemetria e Observabilidade
Tipo	Métrica	Exemplo
Counter	camunda.process.start	Número de processos iniciados
Counter	camunda.process.end	Finalizações bem-sucedidas ou com erro
Timer	camunda.process.duration	Tempo total de execução
Counter	camunda.errors	Erros por origem/motivo

MDC Context:
Cada log carrega automaticamente:

traceId, processInstanceId, businessKey, durationMs, eventType


Exemplo Log JSON

{
"timestamp": "2025-10-23T13:20:42Z",
"level": "INFO",
"logger": "EligibilityDecisionDelegate",
"processInstanceId": "a7b12f3c-45d9-11ef-9fbc-0242ac120002",
"businessKey": "9BWZZZ377VT004251",
"traceId": "fa812b13-d3ce-41da-8a6d-d5c8358f0a5c",
"eventType": "BUSINESS",
"message": "Elegibilidade avaliada - tipo: SPORT, ano: 2019, elegível: true"
}

🧠 Principais Classes
Categoria	Classe	Responsabilidade
Configuração	CamundaConfig, FlywayConfig, OpenApiConfig	Inicialização da engine e infraestrutura
Domínio	Vehicle, TuningJob, CatalogItem	Modelo de dados
Delegates	EligibilityDecisionDelegate, AutoSchedulingDelegate, ExecutionDelegate	Execução de etapas do processo
Listeners	AuditExecutionListener, TelemetryListener	Métricas e logs
Telemetria	AuditLogger, TelemetryService, LogMdcInterceptor	Observabilidade e rastreamento
Controller	TuningController	Endpoints REST
Service	TuningService	Lógica de orquestração e persistência


---

## 🧩 Arquitetura Geral (PlantUML)

```plantuml
@startuml
title TorqueFlow Mechanic - Arquitetura de Alto Nível
skinparam rectangle {
  BackgroundColor #fefefe
  BorderColor #1e3a8a
  Shadowing true
  FontStyle bold
}
actor "Cliente API" as client
rectangle "TorqueFlow Mechanic (Spring Boot)" {
  rectangle "API Layer" {
    [TuningController]
  }
  rectangle "Service Layer" {
    [TuningService]
    [TelemetryService]
  }
  rectangle "Process Engine (Camunda BPM 7.21)" {
    [EligibilityDecisionDelegate]
    [AutoSchedulingDelegate]
    [ExecutionDelegate]
    [AuditExecutionListener]
    [TelemetryListener]
  }
  rectangle "Domain & Persistence" {
    [VehicleRepository]
    [CatalogItemRepository]
    [TuningJobRepository]
  }
  rectangle "Telemetry & Observability" {
    [AuditLogger]
    [LogMdcInterceptor]
    [Micrometer Registry]
  }
  rectangle "Configuration" {
    [CamundaConfig]
    [FlywayConfig]
    [JacksonConfig]
    [OpenApiConfig]
  }
}
client --> [TuningController]
[TuningController] --> [TuningService]
[TuningService] --> [Process Engine (Camunda BPM 7.21)]
[Process Engine (Camunda BPM 7.21)] --> [Domain & Persistence]
[Process Engine (Camunda BPM 7.21)] --> [Telemetry & Observability]
[TuningService] --> [TelemetryService]
@enduml

