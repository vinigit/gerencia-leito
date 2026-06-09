package com.upflow.gerencia_leito.dto;

import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.br.CPF;

public record TransferenciaRequest(
        @CPF(message = "cpf inválido")
        String cpf,

        @NotNull(message = "o leito de destino é obrigatório")
        Long leitoDestinoId
) {
}
