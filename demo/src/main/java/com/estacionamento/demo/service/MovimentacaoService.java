package com.estacionamento.demo.service;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import com.estacionamento.demo.exception.DuplicateResourceException;
import com.estacionamento.demo.exception.ResourceNotFoundException;
import com.estacionamento.demo.model.MovimentacaoEntity;
import com.estacionamento.demo.model.VagaEntity;
import com.estacionamento.demo.model.VeiculoEntity;
import com.estacionamento.demo.model.enums.StatusMovimentacao;
import com.estacionamento.demo.repository.MovimentacaoRepository;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MovimentacaoService {

	private final MovimentacaoRepository movimentacaoRepository;
	private final VeiculoService veiculoService;
	private final VagaService vagaService;

	public MovimentacaoEntity registrarEntrada(String placa, Integer numeroVaga) {

		VeiculoEntity veiculo = veiculoService.buscarPorPlaca(placa);

		boolean veiculoJaEstacionado = movimentacaoRepository
				.findByVeiculoPlacaAndStatus(placa, StatusMovimentacao.ABERTO)

				.isPresent();

		if (veiculoJaEstacionado) {
			throw new DuplicateResourceException("Veículo já estacionado.");
		}

		boolean vagaOcupada = movimentacaoRepository.existsByVagaNumeroAndStatus(numeroVaga, StatusMovimentacao.ABERTO);

		if (vagaOcupada) {
			throw new DuplicateResourceException("Vaga ocupada.");
		}

		VagaEntity vaga = vagaService.buscarPorNumero(numeroVaga);

		vagaService.atualizarOcupacao(vaga, true);

		MovimentacaoEntity movimentacao = new MovimentacaoEntity();

		movimentacao.setVeiculo(veiculo);
		movimentacao.setVaga(vaga);
		movimentacao.setDataEntrada(LocalDateTime.now());
		movimentacao.setStatus(StatusMovimentacao.ABERTO);

		return movimentacaoRepository.save(movimentacao);
	}

	public MovimentacaoEntity registrarSaida(String placa) {

		MovimentacaoEntity movimentacao = movimentacaoRepository
				.findByVeiculoPlacaAndStatus(placa, StatusMovimentacao.ABERTO)

				.orElseThrow(() -> new ResourceNotFoundException("Veículo não está estacionado."));

		movimentacao.setDataSaida(LocalDateTime.now());

		long horas = Duration.between(movimentacao.getDataEntrada(), movimentacao.getDataSaida()).toHours();

		if (horas == 0) {
			horas = 1;
		}

		double valorCalculado = movimentacao.getVeiculo().calcularValor((int) horas);

		movimentacao.setValorPago(BigDecimal.valueOf(valorCalculado));

		movimentacao.setStatus(StatusMovimentacao.FINALIZADO);

		vagaService.atualizarOcupacao(movimentacao.getVaga(), false);

		return movimentacaoRepository.save(movimentacao);
	}

	public List<MovimentacaoEntity> listarEstacionados() {

		return movimentacaoRepository.findByStatus(StatusMovimentacao.ABERTO);
	}

	public List<MovimentacaoEntity> listarHistorico() {

		return movimentacaoRepository.findAll();
	}

	public List<MovimentacaoEntity> buscarHistoricoPorPlaca(String placa) {

		return movimentacaoRepository.findByVeiculoPlaca(placa);
	}
}