package com.upflow.gerencia_leito.controller;

import com.upflow.gerencia_leito.dto.LeitoResponse;
import com.upflow.gerencia_leito.dto.OcupacaoRequest;
import com.upflow.gerencia_leito.dto.TransferenciaRequest;
import com.upflow.gerencia_leito.service.LeitoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/leitos")
public class LeitoController {

    private final LeitoService service;

    public LeitoController(LeitoService service) {
        this.service = service;
    }

    @GetMapping
    public List<LeitoResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public LeitoResponse buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping("/{id}/ocupacao")
    public LeitoResponse ocupar(@PathVariable Long id, @Valid @RequestBody OcupacaoRequest request) {
        return service.ocupar(id, request);
    }

    @DeleteMapping("/{id}/ocupacao")
    public LeitoResponse desocupar(@PathVariable Long id) {
        return service.desocupar(id);
    }

    @PostMapping("/transferencias")
    public LeitoResponse transferir(@Valid @RequestBody TransferenciaRequest request) {
        return service.transferir(request);
    }
}
