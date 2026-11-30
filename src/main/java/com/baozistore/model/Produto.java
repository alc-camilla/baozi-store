package com.baozistore.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * Entidade Produto: o pao chines (baozi) vendido pela loja.
 * Mapeada para a tabela "produto" no MySQL.
 */
@Entity
@Table(name = "produto")
public class Produto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "O nome do produto e obrigatorio")
	@Size(max = 100, message = "O nome deve ter no maximo 100 caracteres")
	@Column(nullable = false, length = 100)
	private String nome;

	// BigDecimal e o tipo correto para dinheiro (double tem erros de arredondamento).
	@NotNull(message = "O preco e obrigatorio")
	@Positive(message = "O preco deve ser maior que zero")
	@Digits(integer = 8, fraction = 2, message = "O preco deve ter no maximo 2 casas decimais")
	@Column(nullable = false, precision = 10, scale = 2) // DECIMAL(10,2) no MySQL
	private BigDecimal preco;

	// true = produto disponivel em estoque; false = esgotado.
	@NotNull(message = "O campo estoque e obrigatorio (true ou false)")
	@Column(nullable = false)
	private Boolean estoque;

	public Produto() {
		// construtor vazio exigido pela JPA
	}

	public Produto(String nome, BigDecimal preco, Boolean estoque) {
		this.nome = nome;
		this.preco = preco;
		this.estoque = estoque;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public BigDecimal getPreco() {
		return preco;
	}

	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}

	public Boolean getEstoque() {
		return estoque;
	}

	public void setEstoque(Boolean estoque) {
		this.estoque = estoque;
	}
}
