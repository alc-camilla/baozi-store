# Baozi Store — API REST

API REST para controle de **clientes**, **produtos** e **pedidos** da Baozi Store (loja de pão chinês).
Trabalho da disciplina *Desenvolvimento Web Back-End*.

**Tecnologias:** Java 17+, Spring Boot 4, Spring Data JPA (Hibernate), MySQL, Maven, Postman.

## Arquitetura (MVC do Spring)

```
src/main/java/com/baozistore/
├── BaoziStoreApplication.java   # classe principal (Run As > Java Application)
├── model/        # Entidades JPA: Cliente, Produto, Pedido
├── repository/   # Interfaces Spring Data JPA
├── service/      # Regras de negócio
├── controller/   # Endpoints REST (JSON)
├── dto/          # PedidoRequest (entrada do POST/PUT de pedidos)
└── exception/    # Tratamento global de erros (respostas JSON)
```

## Entidades

| Entidade | Campos |
|---|---|
| **Cliente** | `id` (Long), `nome` (String), `clienteDesde` (LocalDate, `yyyy-MM-dd`) |
| **Produto** | `id` (Long), `nome` (String), `preco` (BigDecimal), `estoque` (Boolean) |
| **Pedido** | `id` (Long), `cliente` (FK `cliente_id`), `produto` (FK `produto_id`), `quantidade` (Integer) |

## Endpoints

| Método | Rota | Descrição | Status |
|---|---|---|---|
| POST | `/clientes` | Cadastrar cliente | 201 / 400 |
| GET | `/clientes` | Listar clientes | 200 |
| GET | `/clientes/{id}` | Consultar cliente | 200 / 404 |
| PUT | `/clientes/{id}` | Atualizar cliente (opcional) | 200 / 400 / 404 |
| DELETE | `/clientes/{id}` | Excluir cliente | 204 / 404 / 409 |
| POST | `/produtos` | Cadastrar produto | 201 / 400 |
| GET | `/produtos` | Listar produtos | 200 |
| GET | `/produtos/{id}` | Consultar produto | 200 / 404 |
| PUT | `/produtos/{id}` | Atualizar produto (opcional) | 200 / 400 / 404 |
| DELETE | `/produtos/{id}` | Excluir produto | 204 / 404 / 409 |
| POST | `/pedidos` | Registrar pedido | 201 / 400 / 404 |
| GET | `/pedidos` | Listar pedidos | 200 |
| GET | `/pedidos/{id}` | Consultar pedido | 200 / 404 |
| PUT | `/pedidos/{id}` | Atualizar pedido (opcional) | 200 / 400 / 404 |
| DELETE | `/pedidos/{id}` | Excluir pedido | 204 / 404 |

> **409 Conflict:** cliente/produto com pedidos vinculados não pode ser excluído — exclua o pedido antes.
> **400 no pedido:** quantidade ≤ 0 ou produto com `estoque: false`.

### Exemplos de JSON

```json
// POST /clientes
{ "nome": "Maria123456", "clienteDesde": "2026-11-30" }

// POST /produtos
{ "nome": "Baozi de Porco", "preco": 8.50, "estoque": true }

// POST /pedidos
{ "clienteId": 1, "produtoId": 1, "quantidade": 6 }
```

## Como executar (Eclipse)

1. Ter **MySQL** rodando em `localhost:3306`.
2. Ajustar `spring.datasource.username` / `password` em `src/main/resources/application.properties`
   (o banco `baozi_store` é criado automaticamente).
3. Eclipse: **File > Import > Maven > Existing Maven Projects** → selecionar esta pasta.
4. Executar `BaoziStoreApplication` com **Run As > Java Application** (ou *Spring Boot App*, se usar o Spring Tools).
5. A API sobe em `http://localhost:8080`.

Via terminal: `./mvnw spring-boot:run` (Linux/macOS) ou `mvnw.cmd spring-boot:run` (Windows).

## Testes

- **Postman:** importe `postman/baozi-store.postman_collection.json` e edite a variável `nomeCliente`.
- **Automatizado:** `./mvnw test` (usa H2 em memória, não precisa do MySQL).

## Diagrama de caso de uso

![Caso de uso](docs/caso-de-uso.png)
