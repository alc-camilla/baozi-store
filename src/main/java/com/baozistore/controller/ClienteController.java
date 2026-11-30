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

import com.baozistore.model.Cliente;
import com.baozistore.service.ClienteService;

import jakarta.validation.Valid;

/**
 * Endpoints REST de Cliente. Base: /clientes
 */
@RestController
@RequestMapping("/clientes")
public class ClienteController {

	private final ClienteService service;

	public ClienteController(ClienteService service) {
		this.service = service;
	}

	/** POST /clientes -> cadastra um cliente (201 Created). */
	@PostMapping
	public ResponseEntity<Cliente> criar(@Valid @RequestBody Cliente cliente) {
		Cliente salvo = service.criar(cliente);
		URI local = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}").buildAndExpand(salvo.getId()).toUri();
		return ResponseEntity.created(local).body(salvo);
	}

	/** GET /clientes -> lista todos os clientes (200 OK). */
	@GetMapping
	public List<Cliente> listar() {
		return service.listarTodos();
	}

	/** GET /clientes/{id} -> busca um cliente (200 OK ou 404). */
	@GetMapping("/{id}")
	public Cliente buscar(@PathVariable Long id) {
		return service.buscarPorId(id);
	}

	/** PUT /clientes/{id} -> atualiza um cliente (opcional no enunciado). */
	@PutMapping("/{id}")
	public Cliente atualizar(@PathVariable Long id, @Valid @RequestBody Cliente cliente) {
		return service.atualizar(id, cliente);
	}

	/** DELETE /clientes/{id} -> remove um cliente (204 No Content, 404 ou 409). */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		service.deletar(id);
		return ResponseEntity.noContent().build();
	}
}
