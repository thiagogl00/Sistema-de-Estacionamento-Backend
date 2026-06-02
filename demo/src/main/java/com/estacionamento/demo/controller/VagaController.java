package com.estacionamento.demo.controller;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import com.estacionamento.demo.dto.request.VagaRequestDTO;
import com.estacionamento.demo.dto.response.ApiResponseDTO;
import com.estacionamento.demo.dto.response.VagaResponseDTO;
import com.estacionamento.demo.mapper.VagaMapper;
import com.estacionamento.demo.model.VagaEntity;
import com.estacionamento.demo.service.VagaService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/vagas")
@RequiredArgsConstructor
public class VagaController {

	private final VagaService vagaService;

	@PostMapping
	public ResponseEntity<ApiResponseDTO> criar(@Valid @RequestBody VagaRequestDTO dto) {

		VagaEntity vaga = new VagaEntity();
		vaga.setNumero(dto.getNumero());

		VagaEntity salva = vagaService.criar(vaga);

		return ResponseEntity.ok(
				ApiResponseDTO.builder().mensagem("Vaga criada com sucesso.").dados(VagaMapper.toDTO(salva)).build());
	}

	@GetMapping("/livres")
	public ResponseEntity<List<VagaResponseDTO>> listarLivres() {
		List<VagaResponseDTO> lista = vagaService.listarLivres().stream().map(VagaMapper::toDTO)
				.collect(Collectors.toList());

		return ResponseEntity.ok(lista);
	}
}
