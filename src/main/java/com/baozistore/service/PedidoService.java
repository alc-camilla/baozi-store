package com.baozistore.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.baozistore.dto.PedidoRequest;
import com.baozistore.model.Cliente;
import com.baozistore.model.Pedido;
import com.baozistore.model.Produto;
import com.baozistore.repository.ClienteRepository;
import com.baozistore.repository.PedidoRepository;
import com.baozistore.repository.ProdutoRepository;

/**
 * Regras de negocio para registro e gerenciamento de pedidos.
 */
@Service
public class PedidoService {

	private final PedidoRepository pedidoRepository;
	private final ClienteRepository clienteRepository;
	private final ProdutoRepository produtoRepository;

	public PedidoService(
			PedidoRepository pedidoRepository,
			ClienteRepository clienteRepository,
			ProdutoRepository produtoRepository) {
		this.pedidoRepository = pedidoRepository;
		this.clienteRepository = clienteRepository;
		this.produtoRepository = produtoRepository;
	}

	@Transactional(readOnly = true)
	public List<Pedido> listarTodos() {
		return pedidoRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Pedido buscarPorId(Long id) {
		return pedidoRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Pedido com id " + id + " nao encontrado"));
	}

	@Transactional
	public Pedido criar(PedidoRequest request) {
		Cliente cliente = buscarCliente(request.clienteId());
		Produto produto = buscarProdutoDisponivel(request.produtoId());

		Pedido pedido = new Pedido(cliente, produto, request.quantidade());
		return pedidoRepository.save(pedido);
	}

	@Transactional
	public Pedido atualizar(Long id, PedidoRequest request) {
		Pedido existente = buscarPorId(id);
		Cliente cliente = buscarCliente(request.clienteId());
		Produto produto = buscarProdutoDisponivel(request.produtoId());

		existente.setCliente(cliente);
		existente.setProduto(produto);
		existente.setQuantidade(request.quantidade());
		return pedidoRepository.save(existente);
	}

	@Transactional
	public void deletar(Long id) {
		Pedido existente = buscarPorId(id);
		pedidoRepository.delete(existente);
	}

	private Cliente buscarCliente(Long clienteId) {
		return clienteRepository.findById(clienteId)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Cliente com id " + clienteId + " nao encontrado"));
	}

	private Produto buscarProdutoDisponivel(Long produtoId) {
		Produto produto = produtoRepository.findById(produtoId)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Produto com id " + produtoId + " nao encontrado"));

		if (!Boolean.TRUE.equals(produto.getEstoque())) {
			throw new ResponseStatusException(
					HttpStatus.BAD_REQUEST,
					"O produto '" + produto.getNome() + "' esta sem estoque no momento");
		}
		return produto;
	}
}
