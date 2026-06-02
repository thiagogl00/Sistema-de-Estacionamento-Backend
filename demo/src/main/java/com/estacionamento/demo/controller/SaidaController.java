package com.estacionamento.demo.controller;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import com.estacionamento.demo.dto.request.SaidaRequestDTO;
import com.estacionamento.demo.dto.response.ApiResponseDTO;
import com.estacionamento.demo.mapper.MovimentacaoMapper;
import com.estacionamento.demo.model.MovimentacaoEntity;
import com.estacionamento.demo.service.MovimentacaoService;

@RestController
@RequestMapping("/saida")
@RequiredArgsConstructor
public class SaidaController {

	private final MovimentacaoService movimentacaoService;

	@PostMapping
	public ResponseEntity<ApiResponseDTO> registrarSaida(@Valid @RequestBody SaidaRequestDTO dto) {

		MovimentacaoEntity movimentacao = movimentacaoService.registrarSaida(dto.getPlaca());

		return ResponseEntity.ok(ApiResponseDTO.builder().mensagem("Saída registrada com sucesso.")
				.dados(MovimentacaoMapper.toDTO(movimentacao)).build());
	}
}