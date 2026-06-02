package com.estacionamento.demo.controller;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import com.estacionamento.demo.dto.request.VeiculoRequestDTO;
import com.estacionamento.demo.dto.response.ApiResponseDTO;
import com.estacionamento.demo.dto.response.VeiculoResponseDTO;
import com.estacionamento.demo.mapper.VeiculoMapper;
import com.estacionamento.demo.model.CaminhoneteEntity;
import com.estacionamento.demo.model.CarroEntity;
import com.estacionamento.demo.model.MotoEntity;
import com.estacionamento.demo.model.VeiculoEntity;
import com.estacionamento.demo.service.VeiculoService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/veiculos")
@RequiredArgsConstructor
public class VeiculoController {

	private final VeiculoService veiculoService;

	@PostMapping
	public ResponseEntity<ApiResponseDTO> cadastrar(@Valid @RequestBody VeiculoRequestDTO dto) {

		VeiculoEntity veiculo;

		switch (dto.getTipo()) {

		case CARRO -> veiculo = new CarroEntity();
		case MOTO -> veiculo = new MotoEntity();
		case CAMINHONETE -> veiculo = new CaminhoneteEntity();
		default -> throw new RuntimeException("Tipo inválido.");
		}

		veiculo.setPlaca(dto.getPlaca());
		veiculo.setModelo(dto.getModelo());
		veiculo.setCor(dto.getCor());
		veiculo.setTipo(dto.getTipo());

		VeiculoEntity salvo = veiculoService.cadastrar(veiculo);

		return ResponseEntity.ok(ApiResponseDTO.builder().mensagem("Veículo cadastrado com sucesso.")
				.dados(VeiculoMapper.toDTO(salvo)).build());
	}

	@GetMapping
	public ResponseEntity<List<VeiculoResponseDTO>> listarTodos() {

		List<VeiculoResponseDTO> lista = veiculoService.listarTodos().stream().map(VeiculoMapper::toDTO)
				.collect(Collectors.toList());

		return ResponseEntity.ok(lista);
	}

	@GetMapping("/{placa}")
	public ResponseEntity<VeiculoResponseDTO> buscarPorPlaca(@PathVariable String placa) {

		VeiculoEntity veiculo = veiculoService.buscarPorPlaca(placa);

		return ResponseEntity.ok(VeiculoMapper.toDTO(veiculo));
	}
}
