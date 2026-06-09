package com.upflow.gerencia_leito.controller;

import com.upflow.gerencia_leito.dto.LeitoResponse;
import com.upflow.gerencia_leito.service.LeitoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pacientes")
public class PacienteController {

    private final LeitoService service;

    public PacienteController(LeitoService service) {
        this.service = service;
    }

    @GetMapping("/{cpf}/leito")
    public LeitoResponse leitoDoPaciente(@PathVariable String cpf) {
        return service.buscarLeitoPorCpf(cpf);
    }
}
