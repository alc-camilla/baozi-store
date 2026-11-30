package com.baozistore.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.baozistore.model.Produto;
import com.baozistore.repository.PedidoRepository;
import com.baozistore.repository.ProdutoRepository;

/**
 * Regras de negocio para gerenciamento de produtos.
 */
@Service
public class ProdutoService {

	private final ProdutoRepository produtoRepository;
	private final PedidoRepository pedidoRepository;

	public ProdutoService(ProdutoRepository produtoRepository, PedidoRepository pedidoRepository) {
		this.produtoRepository = produtoRepository;
		this.pedidoRepository = pedidoRepository;
	}

	@Transactional(readOnly = true)
	public List<Produto> listarTodos() {
		return produtoRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Produto buscarPorId(Long id) {
		return produtoRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Produto com id " + id + " nao encontrado"));
	}

	@Transactional
	public Produto criar(Produto produto) {
		produto.setId(null);
		return produtoRepository.save(produto);
	}

	@Transactional
	public Produto atualizar(Long id, Produto dadosAtualizados) {
		Produto existente = buscarPorId(id);
		existente.setNome(dadosAtualizados.getNome());
		existente.setPreco(dadosAtualizados.getPreco());
		existente.setEstoque(dadosAtualizados.getEstoque());
		return produtoRepository.save(existente);
	}

	@Transactional
	public void deletar(Long id) {
		Produto existente = buscarPorId(id);
		if (pedidoRepository.existsByProdutoId(id)) {
			throw new ResponseStatusException(
					HttpStatus.CONFLICT,
					"Nao e possivel excluir o produto " + id + " porque existem pedidos vinculados a ele");
		}
		produtoRepository.delete(existente);
	}
}
