package com.estacionamento.demo.exception;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Builder
public class ValidationExceptionResponse {

	private LocalDateTime timestamp;
	private Integer status;
	private String erro;
	private Map<String, String> campos;
}