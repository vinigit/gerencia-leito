package com.upflow.gerencia_leito.repository;

import com.upflow.gerencia_leito.model.Leito;
import org.springframework.data.repository.ListCrudRepository;

import java.util.Optional;

public interface LeitoRepository extends ListCrudRepository<Leito, Long> {

    Optional<Leito> findByPacienteId(Long pacienteId);
}
