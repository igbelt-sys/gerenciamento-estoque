# Gerenciamento de Estoque

Sistema desenvolvido em Java com Spring Boot para o projeto de gerenciamento de estoque e ativos patrimoniais do SENAI-SP.
Nesta etapa, o sistema contempla a pagina inicial, cadastro e login de funcionarios por NIF autorizado e uma area interna simples apos autenticacao.

## Requisitos Funcionais (RF)

- `RF01`: Permitir o cadastro de funcionarios.
- `RF02`: Permitir o login de funcionarios.
- `RF03`: Permitir o logout do sistema.
- `RF04`: Restringir o acesso a area interna para usuarios autenticados.
- `RF05`: Permitir o cadastro somente para funcionarios presentes na tabela de autorizacao.
- `RF06`: Exibir uma tela interna basica apos o login.

## Requisitos Nao Funcionais (RNF)

- `RNF01`: O sistema deve ser desenvolvido em Java 21.
- `RNF02`: O sistema deve utilizar Spring Boot.
- `RNF03`: O sistema deve utilizar PostgreSQL para persistencia dos dados.
- `RNF04`: O sistema deve utilizar Spring Data JPA para acesso ao banco.
- `RNF05`: O sistema deve utilizar Thymeleaf para as paginas web.
- `RNF06`: O sistema deve seguir a arquitetura MVC.
- `RNF07`: O sistema deve validar os dados no backend antes de salvar.
- `RNF08`: O sistema deve controlar autenticacao por sessao.
- `RNF09`: A interface deve seguir a identidade visual institucional do SENAI-SP.

## Rotas

### Web

- `GET /`
- `GET /login`
- `POST /login`
- `GET /cadastro`
- `POST /cadastro`
- `GET /logout`
- `GET /app`

### API

- `POST /funcionarios`
- `GET /funcionarios`
- `POST /funcionarios/login`

## Schema do Banco de Dados

### Tabela `funcionarios`

| Campo | Tipo | Restricao |
|---|---|---|
| `id` | `bigint` | PK, auto incremento |
| `nome` | `varchar(120)` | not null |
| `nif` | `varchar(20)` | not null, unique |
| `senha` | `varchar` | not null |
| `ativo` | `boolean` | not null |

### Tabela `funcionarios_autenticados`

| Campo | Tipo | Restricao |
|---|---|---|
| `id` | `bigint` | PK, auto incremento |
| `nome` | `varchar(120)` | not null |
| `nif` | `varchar(20)` | not null |
| `ativo` | `boolean` | not null |
