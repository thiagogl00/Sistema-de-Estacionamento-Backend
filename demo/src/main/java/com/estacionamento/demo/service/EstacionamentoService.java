package com.estacionamento.demo.service;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EstacionamentoService {

    private final VeiculoService veiculoService;
    private final MovimentacaoService movimentacaoService;
    private final VagaService vagaService;
}