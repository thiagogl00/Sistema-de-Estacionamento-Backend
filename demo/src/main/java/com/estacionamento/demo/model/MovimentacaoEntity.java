package com.estacionamento.demo.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.estacionamento.demo.model.enums.StatusMovimentacao;

@Entity

@Table(name = "movimentacoes")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovimentacaoEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "veiculo_id", nullable = false)
	private VeiculoEntity veiculo;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "vaga_id", nullable = false)
	private VagaEntity vaga;

	@Column(nullable = false)
	private LocalDateTime dataEntrada;
	private LocalDateTime dataSaida;

	@Column(precision = 10, scale = 2)
	private BigDecimal valorPago;

	@Enumerated(EnumType.STRING)
	private StatusMovimentacao status = StatusMovimentacao.ABERTO;
}
