package com.estacionamento.demo.model;

import jakarta.persistence.Entity;

@Entity
public class CaminhoneteEntity extends VeiculoEntity{
	
	@Override
    public double calcularValor(int horas) {

        double valor;

        if (horas <= 1) {
            valor = 5.0;
        } else {
            valor = 5.0 + ((horas - 1) * 3.0);
        }

        return valor * 1.5;
    }
	
}
