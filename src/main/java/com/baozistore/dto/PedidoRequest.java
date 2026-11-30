package com.baozistore.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * DTO (Data Transfer Object) recebido no corpo JSON do POST e PUT de /pedidos.
 * Contem os mesmos campos definidos no DER simplificado:
 * clienteId, produtoId e quantidade.
 *
 * Exemplo de JSON:
 * {
 *   "clienteId": 1,
 *   "produtoId": 1,
 *   "quantidade": 5
 * }
 */
public record PedidoRequest(

		@NotNull(message = "O clienteId e obrigatorio")
		Long clienteId,

		@NotNull(message = "O produtoId e obrigatorio")
		Long produtoId,

		@NotNull(message = "A quantidade e obrigatoria")
		@Positive(message = "A quantidade deve ser maior que zero")
		Integer quantidade) {
}
