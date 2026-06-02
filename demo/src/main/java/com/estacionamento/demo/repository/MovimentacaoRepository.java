package com.estacionamento.demo.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.estacionamento.demo.model.MovimentacaoEntity;
import com.estacionamento.demo.model.enums.StatusMovimentacao;

public interface MovimentacaoRepository extends JpaRepository<MovimentacaoEntity, Long> {

	Optional<MovimentacaoEntity> findByVeiculoPlacaAndStatus(String placa, StatusMovimentacao status);

	List<MovimentacaoEntity> findByStatus(StatusMovimentacao status);

	List<MovimentacaoEntity> findByVeiculoPlaca(String placa);

	boolean existsByVagaNumeroAndStatus(Integer numero, StatusMovimentacao status);

	Long countByStatus(StatusMovimentacao status);

	Long countByDataEntradaBetween(LocalDateTime inicio, LocalDateTime fim);

	@Query("""
			    SELECT COALESCE(SUM(m.valorPago), 0)
			    FROM MovimentacaoEntity m
			    WHERE m.dataSaida BETWEEN :inicio AND :fim
			""")
	BigDecimal faturamentoPeriodo(@Param("inicio") LocalDateTime inicio, @Param("fim") LocalDateTime fim);

}