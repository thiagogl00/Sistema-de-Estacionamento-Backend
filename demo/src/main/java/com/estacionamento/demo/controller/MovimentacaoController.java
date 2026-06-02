package com.estacionamento.demo.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import com.estacionamento.demo.dto.response.MovimentacaoResponseDTO;
import com.estacionamento.demo.mapper.MovimentacaoMapper;
import com.estacionamento.demo.service.MovimentacaoService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/movimentacoes")
@RequiredArgsConstructor
public class MovimentacaoController {

	private final MovimentacaoService movimentacaoService;

	@GetMapping("/estacionados")
	public ResponseEntity<List<MovimentacaoResponseDTO>> listarEstacionados() {
		List<MovimentacaoResponseDTO> lista = movimentacaoService.listarEstacionados().stream()
				.map(MovimentacaoMapper::toDTO).collect(Collectors.toList());

		return ResponseEntity.ok(lista);
	}

	@GetMapping("/historico")
	public ResponseEntity<List<MovimentacaoResponseDTO>> listarHistorico() {
		List<MovimentacaoResponseDTO> lista = movimentacaoService.listarHistorico().stream()
				.map(MovimentacaoMapper::toDTO).collect(Collectors.toList());

		return ResponseEntity.ok(lista);
	}

	@GetMapping("/historico/{placa}")
	public ResponseEntity<List<MovimentacaoResponseDTO>> historicoPorPlaca(@PathVariable String placa) {

		List<MovimentacaoResponseDTO> lista = movimentacaoService.buscarHistoricoPorPlaca(placa).stream()
				.map(MovimentacaoMapper::toDTO).collect(Collectors.toList());

		return ResponseEntity.ok(lista);
	}
}