package com.estacionamento.demo.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VagaRequestDTO {

    @NotNull(message = "Número obrigatório")
    private Integer numero;
}
