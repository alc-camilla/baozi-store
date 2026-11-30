package com.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.baozistore.model.Pedido;

/**
 * Acesso ao banco de dados para a entidade Pedido.
 */
@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

	// Query derivada do nome do metodo: verifica se o cliente possui pedidos vinculados
	boolean existsByClienteId(Long clienteId);

	// Query derivada do nome do metodo: verifica se o produto possui pedidos vinculados
	boolean existsByProdutoId(Long produtoId);
}
