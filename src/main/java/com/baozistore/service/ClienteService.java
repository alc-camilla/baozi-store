package com.baozistore.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.baozistore.model.Cliente;
import com.baozistore.repository.ClienteRepository;
import com.baozistore.repository.PedidoRepository;

/**
 * Regras de negocio para gerenciamento de clientes.
 */
@Service
public class ClienteService {

	private final ClienteRepository clienteRepository;
	private final PedidoRepository pedidoRepository;

	public ClienteService(ClienteRepository clienteRepository, PedidoRepository pedidoRepository) {
		this.clienteRepository = clienteRepository;
		this.pedidoRepository = pedidoRepository;
	}

	@Transactional(readOnly = true)
	public List<Cliente> listarTodos() {
		return clienteRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Cliente buscarPorId(Long id) {
		return clienteRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(
						HttpStatus.NOT_FOUND, "Cliente com id " + id + " nao encontrado"));
	}

	@Transactional
	public Cliente criar(Cliente cliente) {
		// Garante que sempre sera criado um novo registro (ignora id enviado por engano)
		cliente.setId(null);
		return clienteRepository.save(cliente);
	}

	@Transactional
	public Cliente atualizar(Long id, Cliente dadosAtualizados) {
		Cliente existente = buscarPorId(id);
		existente.setNome(dadosAtualizados.getNome());
		existente.setClienteDesde(dadosAtualizados.getClienteDesde());
		return clienteRepository.save(existente);
	}

	@Transactional
	public void deletar(Long id) {
		Cliente existente = buscarPorId(id);
		if (pedidoRepository.existsByClienteId(id)) {
			throw new ResponseStatusException(
					HttpStatus.CONFLICT,
					"Nao e possivel excluir o cliente " + id + " porque existem pedidos vinculados a ele");
		}
		clienteRepository.delete(existente);
	}
}
