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

import com.baozistore.model.Produto;
import com.baozistore.service.ProdutoService;

import jakarta.validation.Valid;

/**
 * Endpoints REST de Produto. Base: /produtos
 */
@RestController
@RequestMapping("/produtos")
public class ProdutoController {

	private final ProdutoService service;

	public ProdutoController(ProdutoService service) {
		this.service = service;
	}

	/** POST /produtos -> cadastra um produto (201 Created). */
	@PostMapping
	public ResponseEntity<Produto> criar(@Valid @RequestBody Produto produto) {
		Produto salvo = service.criar(produto);
		URI local = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}").buildAndExpand(salvo.getId()).toUri();
		return ResponseEntity.created(local).body(salvo);
	}

	/** GET /produtos -> lista todos os produtos (200 OK). */
	@GetMapping
	public List<Produto> listar() {
		return service.listarTodos();
	}

	/** GET /produtos/{id} -> busca um produto (200 OK ou 404). */
	@GetMapping("/{id}")
	public Produto buscar(@PathVariable Long id) {
		return service.buscarPorId(id);
	}

	/** PUT /produtos/{id} -> atualiza um produto (opcional no enunciado). */
	@PutMapping("/{id}")
	public Produto atualizar(@PathVariable Long id, @Valid @RequestBody Produto produto) {
		return service.atualizar(id, produto);
	}

	/** DELETE /produtos/{id} -> remove um produto (204 No Content, 404 ou 409). */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		service.deletar(id);
		return ResponseEntity.noContent().build();
	}
}
