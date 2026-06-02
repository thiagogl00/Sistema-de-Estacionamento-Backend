package com.estacionamento.demo.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EntradaRequestDTO {

	@NotBlank(message = "Placa obrigatória")
	private String placa;

	@NotNull(message = "Número da vaga obrigatório")
	private Integer numeroVaga;
}