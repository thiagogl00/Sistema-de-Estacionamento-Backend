package com.estacionamento.demo.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ApiResponseDTO {

    private String mensagem;
    private Object dados;
}
