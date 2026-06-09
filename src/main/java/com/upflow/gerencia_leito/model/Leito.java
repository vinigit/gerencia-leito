package com.upflow.gerencia_leito.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("leito")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Leito {

    @Id
    private Long id;

    private String codigo;

    private Long pacienteId;
}
