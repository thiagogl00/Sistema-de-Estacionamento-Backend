package com.estacionamento.demo.model;

import jakarta.persistence.Entity;

@Entity
public class CarroEntity extends VeiculoEntity{
	
	@Override
    public double calcularValor(int horas) {

        if (horas <= 1) {
            return 5.0;
        }

        return 5.0 + ((horas - 1) * 3.0);
    }

}
