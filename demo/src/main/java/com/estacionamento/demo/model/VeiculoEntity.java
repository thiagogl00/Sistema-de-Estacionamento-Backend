package com.estacionamento.demo.model;

import com.estacionamento.demo.model.enums.TipoVeiculo;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity

@Table(name = "veiculos")

@Inheritance(strategy = InheritanceType.JOINED)

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public abstract class VeiculoEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	@Column(nullable = false, unique = true)
	private String placa;

	@Column(nullable = false)
	private String modelo;

	@Column(nullable = false)
	private String cor;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private TipoVeiculo tipo;

	public abstract double calcularValor(int horas);

}
