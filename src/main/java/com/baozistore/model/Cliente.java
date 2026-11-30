package com.baozistore.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

/**
 * Entidade Cliente: representa uma pessoa que compra na Baozi Store.
 * Mapeada para a tabela "cliente" no MySQL.
 */
@Entity
@Table(name = "cliente")
public class Cliente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // AUTO_INCREMENT no MySQL
	private Long id;

	@NotBlank(message = "O nome do cliente e obrigatorio")
	@Size(max = 100, message = "O nome deve ter no maximo 100 caracteres")
	@Column(nullable = false, length = 100)
	private String nome;

	@NotNull(message = "A data clienteDesde e obrigatoria (formato yyyy-MM-dd)")
	@PastOrPresent(message = "A data clienteDesde nao pode estar no futuro")
	@Column(name = "cliente_desde", nullable = false)
	private LocalDate clienteDesde;

	public Cliente() {
		// construtor vazio exigido pela JPA
	}

	public Cliente(String nome, LocalDate clienteDesde) {
		this.nome = nome;
		this.clienteDesde = clienteDesde;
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

	public LocalDate getClienteDesde() {
		return clienteDesde;
	}

	public void setClienteDesde(LocalDate clienteDesde) {
		this.clienteDesde = clienteDesde;
	}
}
