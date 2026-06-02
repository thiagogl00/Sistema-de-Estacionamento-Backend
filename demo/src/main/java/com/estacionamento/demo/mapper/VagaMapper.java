package com.estacionamento.demo.mapper;

import com.estacionamento.demo.dto.response.VagaResponseDTO;
import com.estacionamento.demo.model.VagaEntity;

public class VagaMapper {

	public static VagaResponseDTO toDTO(VagaEntity vaga) {

		return VagaResponseDTO.builder().id(vaga.getId()).numero(vaga.getNumero()).ocupada(vaga.getOcupada()).build();
	}
}
