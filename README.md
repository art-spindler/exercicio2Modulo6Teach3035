# Exercício 2 - API de Produtos

Evolução da API do Exercício 1 utilizando Spring Data JPA, banco H2 em memória, DTOs de Request/Response, Swagger e tratamento básico de exceções.

## Tecnologias
- Java 17
- Spring Boot
- Spring Web MVC
- Spring Data JPA
- H2 Database
- Springdoc OpenAPI / Swagger UI

## Como executar
Abra o projeto no IntelliJ como um projeto Maven e execute a classe `Exercicio2Application`.

O banco H2 é criado em memória. Os dados permanecem enquanto a aplicação estiver em execução e são apagados quando ela é encerrada.

Configurações principais em `src/main/resources/application.properties`.

## Documentação
Com a aplicação em execução:
- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- Console H2: http://localhost:8080/h2-console

Para acessar o console H2:
- JDBC URL: `jdbc:h2:mem:produtosdb`
- User Name: `sa`
- Password: deixe em branco.

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| GET | `/produtos` | Lista todos os produtos |
| GET | `/produtos?de=2026-01-01T00:00:00&ate=2026-12-31T23:59:59` | Filtra pela data de criação |
| GET | `/produtos/{id}` | Busca um produto |
| POST | `/produtos` | Cadastra um produto |
| PATCH | `/produtos/{id}` | Atualiza nome e/ou preço |
| DELETE | `/produtos/{id}` | Remove um produto |

### Exemplo de POST
```json
{
  "nome": "Teclado",
  "preco": 199.90
}
```

### Exemplo de PATCH
É possível enviar apenas o campo que deseja alterar:
```json
{
  "preco": 219.90
}
```

## Tratamento básico de exceções
- `404 Not Found`: produto com o ID informado não existe.
- `400 Bad Request`: dados inválidos, corpo JSON ausente/inválido, parâmetro inválido ou intervalo de datas incorreto.
- `201 Created`: produto criado com o endereço do novo recurso no cabeçalho `Location`.
- `204 No Content`: produto removido com sucesso.

## Organização dos pacotes
Todos os pacotes da aplicação estão dentro de `com.exerciciosmodulo6.exercicio2`:
- `controller`: endpoints REST.
- `dto.req`: objetos recebidos nas requisições.
- `dto.res`: objetos devolvidos nas respostas.
- `exception`: exceção específica e tratamento global.
- `model`: entidade JPA `Produto`.
- `repository`: acesso ao banco de dados.
- `service`: regras da aplicação.
