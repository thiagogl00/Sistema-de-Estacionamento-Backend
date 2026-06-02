package com.estacionamento.demo.exception;

public class ResourceNotFoundException extends RuntimeException {

	public ResourceNotFoundException(String mensagem) {

		super(mensagem);
	}
}