package com.estacionamento.demo.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Getter
@Builder
public class VagaResponseDTO {

    private UUID id;
    private Integer numero;
    private Boolean ocupada;
}
