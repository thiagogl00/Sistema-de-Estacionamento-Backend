package com.estacionamento.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.estacionamento.demo.model.VeiculoEntity;

import java.util.Optional;
import java.util.UUID;

public interface VeiculoRepository extends JpaRepository<VeiculoEntity, UUID> {
	
	Optional<VeiculoEntity> findByPlaca(String placa);

    boolean existsByPlaca(String placa);
}
