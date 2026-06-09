package com.upflow.gerencia_leito.service;

import com.upflow.gerencia_leito.dto.LeitoResponse;
import com.upflow.gerencia_leito.dto.OcupacaoRequest;
import com.upflow.gerencia_leito.dto.TransferenciaRequest;
import com.upflow.gerencia_leito.exception.RecursoNaoEncontradoException;
import com.upflow.gerencia_leito.exception.RegraNegocioException;
import com.upflow.gerencia_leito.model.Leito;
import com.upflow.gerencia_leito.model.Paciente;
import com.upflow.gerencia_leito.repository.LeitoRepository;
import com.upflow.gerencia_leito.repository.PacienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LeitoService {

    private final LeitoRepository leitoRepository;
    private final PacienteRepository pacienteRepository;

    public LeitoService(LeitoRepository leitoRepository, PacienteRepository pacienteRepository) {
        this.leitoRepository = leitoRepository;
        this.pacienteRepository = pacienteRepository;
    }

    @Transactional(readOnly = true)
    public List<LeitoResponse> listar() {
        return leitoRepository.findAll().stream()
                .map(this::montarResposta)
                .toList();
    }

    @Transactional(readOnly = true)
    public LeitoResponse buscarPorId(Long id) {
        return montarResposta(buscarLeito(id));
    }

    @Transactional
    public LeitoResponse ocupar(Long leitoId, OcupacaoRequest request) {
        Leito leito = buscarLeito(leitoId);
        if (leito.getPacienteId() != null) {
            throw new RegraNegocioException("O leito " + leito.getCodigo() + " já está ocupado");
        }

        Paciente paciente = pacienteRepository.findByCpf(request.cpf())
                .orElseGet(() -> pacienteRepository.save(
                        Paciente.builder().nome(request.nome()).cpf(request.cpf()).build()));

        leitoRepository.findByPacienteId(paciente.getId()).ifPresent(l -> {
            throw new RegraNegocioException(
                    "Paciente já está internado no leito " + l.getCodigo());
        });

        leito.setPacienteId(paciente.getId());
        return montarResposta(leitoRepository.save(leito));
    }

    @Transactional
    public LeitoResponse desocupar(Long leitoId) {
        Leito leito = buscarLeito(leitoId);
        if (leito.getPacienteId() == null) {
            throw new RegraNegocioException("O leito " + leito.getCodigo() + " já está livre");
        }
        leito.setPacienteId(null);
        return montarResposta(leitoRepository.save(leito));
    }

    @Transactional
    public LeitoResponse transferir(TransferenciaRequest request) {
        Paciente paciente = pacienteRepository.findByCpf(request.cpf())
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Paciente não encontrado para o CPF " + request.cpf()));

        Leito origem = leitoRepository.findByPacienteId(paciente.getId())
                .orElseThrow(() -> new RegraNegocioException(
                        "Paciente não está internado em nenhum leito"));

        Leito destino = buscarLeito(request.leitoDestinoId());

        if (origem.getId().equals(destino.getId())) {
            throw new RegraNegocioException("O paciente já está no leito informado");
        }
        if (destino.getPacienteId() != null) {
            throw new RegraNegocioException("O leito " + destino.getCodigo() + " já está ocupado");
        }

        origem.setPacienteId(null);
        leitoRepository.save(origem);

        destino.setPacienteId(paciente.getId());
        return montarResposta(leitoRepository.save(destino));
    }

    @Transactional(readOnly = true)
    public LeitoResponse buscarLeitoPorCpf(String cpf) {
        Paciente paciente = pacienteRepository.findByCpf(cpf)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Paciente não encontrado para o CPF " + cpf));

        Leito leito = leitoRepository.findByPacienteId(paciente.getId())
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Paciente não está internado em nenhum leito"));

        return montarResposta(leito);
    }

    private Leito buscarLeito(Long id) {
        return leitoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Leito não encontrado: " + id));
    }

    private LeitoResponse montarResposta(Leito leito) {
        Paciente paciente = leito.getPacienteId() == null
                ? null
                : pacienteRepository.findById(leito.getPacienteId()).orElse(null);
        return LeitoResponse.of(leito, paciente);
    }
}
