package com.baozistore.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.baozistore.dto.PedidoRequest;
import com.baozistore.model.Pedido;
import com.baozistore.service.PedidoService;

import jakarta.validation.Valid;

/**
 * Endpoints REST de Pedido. Base: /pedidos
 *
 * Entrada (POST/PUT): { "clienteId": 1, "produtoId": 1, "quantidade": 5 }
 * Saida: o pedido com os dados completos do cliente e do produto.
 */
@RestController
@RequestMapping("/pedidos")
public class PedidoController {

	private final PedidoService service;

	public PedidoController(PedidoService service) {
		this.service = service;
	}

	/** POST /pedidos -> registra um pedido (201 Created, 400 ou 404). */
	@PostMapping
	public ResponseEntity<Pedido> criar(@Valid @RequestBody PedidoRequest request) {
		Pedido salvo = service.criar(request);
		URI local = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}").buildAndExpand(salvo.getId()).toUri();
		return ResponseEntity.created(local).body(salvo);
	}

	/** GET /pedidos -> lista todos os pedidos (200 OK). */
	@GetMapping
	public List<Pedido> listar() {
		return service.listarTodos();
	}

	/** GET /pedidos/{id} -> busca um pedido (200 OK ou 404). */
	@GetMapping("/{id}")
	public Pedido buscar(@PathVariable Long id) {
		return service.buscarPorId(id);
	}

	/** PUT /pedidos/{id} -> atualiza um pedido (opcional no enunciado). */
	@PutMapping("/{id}")
	public Pedido atualizar(@PathVariable Long id, @Valid @RequestBody PedidoRequest request) {
		return service.atualizar(id, request);
	}

	/** DELETE /pedidos/{id} -> remove um pedido (204 No Content ou 404). */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		service.deletar(id);
		return ResponseEntity.noContent().build();
	}
}
