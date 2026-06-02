package com.estacionamento.demo.controller;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import com.estacionamento.demo.dto.request.EntradaRequestDTO;
import com.estacionamento.demo.dto.response.ApiResponseDTO;
import com.estacionamento.demo.mapper.MovimentacaoMapper;
import com.estacionamento.demo.model.MovimentacaoEntity;
import com.estacionamento.demo.service.MovimentacaoService;

@RestController
@RequestMapping("/entrada")
@RequiredArgsConstructor
public class EntradaController {

	private final MovimentacaoService movimentacaoService;

	@PostMapping
	public ResponseEntity<ApiResponseDTO> registrarEntrada(@Valid @RequestBody EntradaRequestDTO dto) {

		MovimentacaoEntity movimentacao = movimentacaoService.registrarEntrada(dto.getPlaca(), dto.getNumeroVaga());

		return ResponseEntity.ok(ApiResponseDTO.builder().mensagem("Entrada registrada com sucesso.")
				.dados(MovimentacaoMapper.toDTO(movimentacao)).build());
	}
}