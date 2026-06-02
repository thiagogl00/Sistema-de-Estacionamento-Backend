package com.estacionamento.demo.service;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import com.estacionamento.demo.exception.DuplicateResourceException;
import com.estacionamento.demo.exception.ResourceNotFoundException;
import com.estacionamento.demo.model.VagaEntity;
import com.estacionamento.demo.repository.VagaRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VagaService {

	private final VagaRepository vagaRepository;

	public VagaEntity criar(VagaEntity vaga) {

		boolean vagaExiste = vagaRepository.existsByNumero(vaga.getNumero());

		if (vagaExiste) {

			throw new DuplicateResourceException("Vaga já cadastrada.");
		}

		return vagaRepository.save(vaga);
	}

	public VagaEntity buscarPorNumero(Integer numero) {

		return vagaRepository.findByNumero(numero)
				.orElseThrow(() -> new ResourceNotFoundException("Vaga não encontrada."));
	}

	public List<VagaEntity> listarLivres() {

		return vagaRepository.findByOcupadaFalse();
	}

	public void atualizarOcupacao(VagaEntity vaga, boolean ocupada) {

		vaga.setOcupada(ocupada);

		vagaRepository.save(vaga);
	}
}