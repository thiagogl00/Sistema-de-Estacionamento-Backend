package com.estacionamento.demo.service;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import com.estacionamento.demo.exception.DuplicateResourceException;
import com.estacionamento.demo.exception.ResourceNotFoundException;
import com.estacionamento.demo.model.VeiculoEntity;
import com.estacionamento.demo.repository.VeiculoRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VeiculoService {

	private final VeiculoRepository veiculoRepository;

	public VeiculoEntity cadastrar(VeiculoEntity veiculo) {

		boolean placaExiste = veiculoRepository.existsByPlaca(veiculo.getPlaca());

		if (placaExiste) {

			throw new DuplicateResourceException("Placa já cadastrada.");
		}

		return veiculoRepository.save(veiculo);
	}

	public VeiculoEntity buscarPorPlaca(String placa) {

		return veiculoRepository.findByPlaca(placa)

				.orElseThrow(() -> new ResourceNotFoundException("Veículo não encontrado."));
	}

	public List<VeiculoEntity> listarTodos() {

		return veiculoRepository.findAll();
	}
}