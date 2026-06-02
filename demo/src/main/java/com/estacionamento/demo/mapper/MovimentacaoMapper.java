package com.estacionamento.demo.mapper;

import com.estacionamento.demo.dto.response.MovimentacaoResponseDTO;
import com.estacionamento.demo.model.MovimentacaoEntity;

public class MovimentacaoMapper {

	public static MovimentacaoResponseDTO toDTO(MovimentacaoEntity movimentacao) {

		return MovimentacaoResponseDTO.builder().id(movimentacao.getId()).placa(movimentacao.getVeiculo().getPlaca())
				.modelo(movimentacao.getVeiculo().getModelo()).vaga(movimentacao.getVaga().getNumero())
				.dataEntrada(movimentacao.getDataEntrada()).dataSaida(movimentacao.getDataSaida())
				.valorPago(movimentacao.getValorPago()).status(movimentacao.getStatus()).build();
	}
}
