package com.upflow.gerencia_leito.dto;

import com.upflow.gerencia_leito.model.Leito;
import com.upflow.gerencia_leito.model.Paciente;
import com.upflow.gerencia_leito.model.StatusLeito;

public record LeitoResponse(
        Long id,
        String codigo,
        StatusLeito status,
        PacienteResponse paciente
) {
    public static LeitoResponse of(Leito leito, Paciente paciente) {
        StatusLeito status = leito.getPacienteId() == null ? StatusLeito.LIVRE : StatusLeito.OCUPADO;
        PacienteResponse pacienteResponse = paciente == null ? null : PacienteResponse.of(paciente);
        return new LeitoResponse(leito.getId(), leito.getCodigo(), status, pacienteResponse);
    }
}
