package com.estacionamento.demo.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.estacionamento.demo.model.enums.StatusMovimentacao;

@Getter
@Builder
public class MovimentacaoResponseDTO {

    private UUID id;
    private String placa;
    private String modelo;
    private Integer vaga;
    private LocalDateTime dataEntrada;
    private LocalDateTime dataSaida;
    private BigDecimal valorPago;
    private StatusMovimentacao status;
}