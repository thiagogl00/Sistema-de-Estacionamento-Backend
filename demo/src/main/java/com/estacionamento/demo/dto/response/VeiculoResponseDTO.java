package com.estacionamento.demo.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

import com.estacionamento.demo.model.enums.TipoVeiculo;

@Getter
@Builder
public class VeiculoResponseDTO {

    private UUID id;
    private String placa;
    private String modelo;
    private String cor;
    private TipoVeiculo tipo;
}
