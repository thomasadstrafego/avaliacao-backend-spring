# Avaliação Parcial · Desenvolvimento Back-End

Duas APIs RESTful em **Java 21 + Spring Boot 4 + MySQL**, uma por questão da avaliação. Cada pasta é um projeto Maven independente.

| Questão | Pasta | Rota | Banco |
|---|---|---|---|
| 02 · Catálogo de livros | [`cadastro-livros`](cadastro-livros) | `/livros` | `biblioteca_db` |
| 18 · Cadastro de voluntários | [`cadastro-voluntarios`](cadastro-voluntarios) | `/voluntarios` | `voluntarios_db` |

## Tecnologias

- Spring Web MVC, Spring Data JPA, Bean Validation
- MySQL Driver, Lombok, DevTools
- SpringDoc OpenAPI (Swagger UI)
- Bruno para a coleção de requisições

## Organização do código

Cada projeto segue a mesma separação em camadas:

```
controller   recebe as requisições e define as respostas HTTP
service      executa as operações da aplicação
repository   acessa os dados persistidos (JpaRepository)
model        entidade JPA mapeada para a tabela
recorde      records de entrada (Request) e saída (Response) em JSON
exception    exceção de "não encontrado" e tratador global de erros
```

## Rotas

Vale para os dois projetos, trocando `/livros` por `/voluntarios`.

| Método | Rota | O que faz | Resposta |
|---|---|---|---|
| POST | `/livros` | cadastrar | 201 Created |
| GET | `/livros` | listar todos | 200 OK |
| GET | `/livros/{id}` | consultar por id | 200 OK · 404 se não existir |
| PUT | `/livros/{id}` | atualizar | 200 OK · 404 se não existir |
| DELETE | `/livros/{id}` | excluir | 204 No Content · 404 se não existir |

Dados inválidos em POST ou PUT devolvem **400 Bad Request** com a lista dos campos recusados.

## Validações pedidas

- **Questão 02:** `quantidadeExemplares` é obrigatória e precisa ser um número inteiro igual ou superior a zero.
- **Questão 18:** `email` é obrigatório e precisa ter formato válido (`nome@dominio.extensao`).

## Como rodar

1. Ter o MySQL Server ligado na porta 3306. O usuário e a senha ficam em `src/main/resources/application.properties` (`spring.datasource.username` e `spring.datasource.password`). O banco é criado sozinho na primeira execução.
2. Abrir a pasta do projeto no IntelliJ IDEA e esperar o Maven baixar as dependências.
3. Rodar a classe principal (`CadastroLivrosApplication` ou `CadastroVoluntariosApplication`).
4. Esperar no console `Tomcat started on port 8081`.

Pela linha de comando, dentro da pasta do projeto:

```
./mvnw spring-boot:run
```

Os dois projetos usam a porta 8081, então roda um de cada vez.

## Endereços

- API: `http://localhost:8081/livros` ou `http://localhost:8081/voluntarios`
- Swagger UI: `http://localhost:8081/swagger-ui.html`

## Coleção do Bruno

Cada projeto tem a pasta `bruno` com 7 requisições, na ordem da demonstração:

1. cadastrar (201)
2. listar (200)
3. consultar por id (200)
4. atualizar (200)
5. cadastrar com dados inválidos (400)
6. excluir (204)
7. consultar o id excluído (404)

No Bruno: **Open Collection**, escolher a pasta `bruno` do projeto e executar de 01 a 07.

## Conferir no MySQL Workbench

```sql
SELECT * FROM biblioteca_db.livros;
SELECT * FROM voluntarios_db.voluntarios;
```
