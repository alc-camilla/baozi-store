package com.baozistore.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * Entidade Pedido: um cliente compra UM produto em determinada quantidade.
 *
 * No DER, o pedido possui clienteId e produtoId. Aqui eles sao mapeados com
 * {@code @ManyToOne} + {@code @JoinColumn}, o que gera no MySQL as colunas
 * "cliente_id" e "produto_id" como CHAVES ESTRANGEIRAS (FK) para as tabelas
 * cliente e produto. Assim o banco garante que nao existe pedido apontando
 * para cliente ou produto inexistente.
 *
 * Relacionamentos (iguais ao DER):
 * - Um Cliente "faz" zero ou muitos Pedidos  (Pedido N : 1 Cliente)
 * - Um Produto e "vendido em" zero ou muitos Pedidos (Pedido N : 1 Produto)
 */
@Entity
@Table(name = "pedido")
public class Pedido {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "cliente_id", nullable = false)
	private Cliente cliente;

	@ManyToOne(optional = false)
	@JoinColumn(name = "produto_id", nullable = false)
	private Produto produto;

	@Column(nullable = false)
	private Integer quantidade;

	public Pedido() {
		// construtor vazio exigido pela JPA
	}

	public Pedido(Cliente cliente, Produto produto, Integer quantidade) {
		this.cliente = cliente;
		this.produto = produto;
		this.quantidade = quantidade;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Produto getProduto() {
		return produto;
	}

	public void setProduto(Produto produto) {
		this.produto = produto;
	}

	public Integer getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}
}
