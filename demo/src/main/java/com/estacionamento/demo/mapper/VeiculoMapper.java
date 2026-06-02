package com.estacionamento.demo.mapper;

import com.estacionamento.demo.dto.response.VeiculoResponseDTO;
import com.estacionamento.demo.model.VeiculoEntity;

public class VeiculoMapper {

	public static VeiculoResponseDTO toDTO(VeiculoEntity veiculo) {

		return VeiculoResponseDTO.builder().id(veiculo.getId()).placa(veiculo.getPlaca()).modelo(veiculo.getModelo())
				.cor(veiculo.getCor()).tipo(veiculo.getTipo()).build();
	}
}
