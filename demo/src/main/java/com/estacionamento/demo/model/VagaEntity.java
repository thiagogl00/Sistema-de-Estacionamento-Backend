package com.estacionamento.demo.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity

@Table(name = "vagas")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VagaEntity {

	@Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private Integer numero;

    @Column(nullable = false)
    private Boolean ocupada = false;
}
