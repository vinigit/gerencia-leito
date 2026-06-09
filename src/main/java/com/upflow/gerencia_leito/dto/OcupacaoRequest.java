package com.upflow.gerencia_leito.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.br.CPF;


public record OcupacaoRequest(
        @NotBlank(message = "o nome do paciente é obrigatório")
        String nome,

        @NotBlank(message = "o cpf do paciente é obrigatório")
        @CPF(message = "cpf inválido")
        String cpf
) {
}
