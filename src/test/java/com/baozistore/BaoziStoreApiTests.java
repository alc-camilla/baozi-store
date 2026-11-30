package com.baozistore;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Teste de integracao do fluxo completo da API (roda com H2 em memoria).
 * No Eclipse: botao direito na classe > Run As > JUnit Test.
 */
@SpringBootTest
@AutoConfigureMockMvc
class BaoziStoreApiTests {

	@Autowired
	private MockMvc mvc;

	@Test
	void fluxoCompletoClienteProdutoPedido() throws Exception {
		// cria cliente
		mvc.perform(post("/clientes").contentType(MediaType.APPLICATION_JSON)
				.content("{\"nome\":\"Teste123456\",\"clienteDesde\":\"2025-01-10\"}"))
				.andExpect(status().isCreated())
				.andExpect(header().exists("Location"))
				.andExpect(jsonPath("$.id").value(1))
				.andExpect(jsonPath("$.clienteDesde").value("2025-01-10"));

		// cria produto
		mvc.perform(post("/produtos").contentType(MediaType.APPLICATION_JSON)
				.content("{\"nome\":\"Baozi de Porco\",\"preco\":8.50,\"estoque\":true}"))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").value(1));

		// cria pedido
		mvc.perform(post("/pedidos").contentType(MediaType.APPLICATION_JSON)
				.content("{\"clienteId\":1,\"produtoId\":1,\"quantidade\":6}"))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.cliente.nome").value("Teste123456"))
				.andExpect(jsonPath("$.produto.nome").value("Baozi de Porco"))
				.andExpect(jsonPath("$.quantidade").value(6));

		// listagens e consulta por id
		mvc.perform(get("/clientes")).andExpect(status().isOk()).andExpect(jsonPath("$", hasSize(1)));
		mvc.perform(get("/produtos")).andExpect(status().isOk()).andExpect(jsonPath("$", hasSize(1)));
		mvc.perform(get("/pedidos")).andExpect(status().isOk()).andExpect(jsonPath("$", hasSize(1)));
		mvc.perform(get("/pedidos/1")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));

		// erros esperados
		mvc.perform(get("/clientes/999")).andExpect(status().isNotFound())
				.andExpect(jsonPath("$.erro").value("Cliente com id 999 nao encontrado"));
		mvc.perform(delete("/clientes/1")).andExpect(status().isConflict());
		mvc.perform(post("/pedidos").contentType(MediaType.APPLICATION_JSON)
				.content("{\"clienteId\":1,\"produtoId\":1,\"quantidade\":0}"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.campos.quantidade").exists());

		// delete: primeiro o pedido, depois cliente e produto
		mvc.perform(delete("/pedidos/1")).andExpect(status().isNoContent());
		mvc.perform(get("/pedidos/1")).andExpect(status().isNotFound());
		mvc.perform(delete("/clientes/1")).andExpect(status().isNoContent());
		mvc.perform(delete("/produtos/1")).andExpect(status().isNoContent());
	}
}
