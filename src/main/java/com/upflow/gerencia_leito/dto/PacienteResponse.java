package com.upflow.gerencia_leito.dto;

import com.upflow.gerencia_leito.model.Paciente;

public record PacienteResponse(
        Long id,
        String nome,
        String cpf
) {
    public static PacienteResponse of(Paciente paciente) {
        return new PacienteResponse(paciente.getId(), paciente.getNome(), paciente.getCpf());
    }
}
