package br.com.torqueFlow.mechanic.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TuningRequest(
        @NotBlank String vin,
        @NotBlank String modelo,
        @NotNull Integer ano,
        @NotBlank String clienteId,
        @NotBlank String objetivoTuning
) { }
