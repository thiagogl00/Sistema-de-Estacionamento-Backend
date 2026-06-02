package com.estacionamento.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.estacionamento.demo.model.VagaEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface VagaRepository extends JpaRepository<VagaEntity, UUID> {
	
	Optional<VagaEntity> findByNumero(Integer numero);

	List<VagaEntity> findByOcupadaFalse();

	boolean existsByNumero(Integer numero);

	Long countByOcupadaTrue();

	Long countByOcupadaFalse();
}
