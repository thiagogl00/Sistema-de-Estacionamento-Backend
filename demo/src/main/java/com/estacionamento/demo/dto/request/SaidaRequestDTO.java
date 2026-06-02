package com.estacionamento.demo.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SaidaRequestDTO {

    @NotBlank(message = "Placa obrigatória")
    private String placa;
}
