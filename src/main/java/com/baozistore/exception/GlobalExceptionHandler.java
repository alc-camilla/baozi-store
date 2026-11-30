package com.baozistore.exception;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;

/**
 * Intercepta excecoes da aplicacao e devolve respostas JSON padronizadas e legiveis no Postman.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResponseStatusException.class)
	public ResponseEntity<Map<String, Object>> tratarResponseStatus(ResponseStatusException ex) {
		return ResponseEntity.status(ex.getStatusCode())
				.body(corpo(ex.getStatusCode().value(), ex.getReason()));
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> tratarValidacao(MethodArgumentNotValidException ex) {
		Map<String, String> campos = new LinkedHashMap<>();
		for (FieldError fe : ex.getBindingResult().getFieldErrors()) {
			campos.put(fe.getField(), fe.getDefaultMessage());
		}
		Map<String, Object> body = corpo(HttpStatus.BAD_REQUEST.value(), "Dados invalidos");
		body.put("campos", campos);
		return ResponseEntity.badRequest().body(body);
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<Map<String, Object>> tratarJsonInvalido(HttpMessageNotReadableException ex) {
		return ResponseEntity.badRequest().body(corpo(HttpStatus.BAD_REQUEST.value(),
				"JSON invalido ou mal formatado. Verifique os tipos dos campos e datas no formato yyyy-MM-dd."));
	}

	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<Map<String, Object>> tratarTipoInvalido(MethodArgumentTypeMismatchException ex) {
		return ResponseEntity.badRequest().body(corpo(HttpStatus.BAD_REQUEST.value(),
				"Valor invalido para o parametro '" + ex.getName() + "': " + ex.getValue()));
	}

	// 409 - o banco recusou a operacao (ex.: chave estrangeira em uso)
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<Map<String, Object>> tratarIntegridade(DataIntegrityViolationException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(corpo(HttpStatus.CONFLICT.value(),
				"Operacao viola a integridade dos dados (registro possivelmente vinculado a outro)"));
	}

	private Map<String, Object> corpo(int status, String mensagem) {
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("timestamp", LocalDateTime.now().toString());
		body.put("status", status);
		body.put("erro", mensagem);
		return body;
	}
}
