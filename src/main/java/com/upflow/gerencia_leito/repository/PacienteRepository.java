package com.upflow.gerencia_leito.repository;

import com.upflow.gerencia_leito.model.Paciente;
import org.springframework.data.repository.ListCrudRepository;

import java.util.Optional;

public interface PacienteRepository extends ListCrudRepository<Paciente, Long> {

    Optional<Paciente> findByCpf(String cpf);
}
