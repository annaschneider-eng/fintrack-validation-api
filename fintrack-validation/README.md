# FinTrack Validation API

API REST simples em Java e Spring Boot para validar transações financeiras usando o padrão de projeto **Chain of Responsibility**.

## Objetivo

Receber uma transação e executar uma sequência de validações. Cada validador verifica uma regra e encaminha a transação ao próximo validador somente quando a regra atual é aprovada.

## Tecnologias

- Java 21
- Spring Boot 3
- Spring Web
- Maven
- JUnit 5

## Padrão aplicado: Chain of Responsibility

A cadeia é montada no `TransactionService`, nesta ordem:

1. `ValueValidation`: exige um valor maior que zero.
2. `CategoryValidation`: exige uma categoria preenchida.
3. `TypeValidation`: aceita somente `INCOME` ou `EXPENSE`.

Se uma regra falhar, o fluxo é interrompido e a API retorna HTTP 400.

## Como executar

É necessário ter Java 21 e Maven instalados.

Na pasta do projeto, execute:

```bash
mvn spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

## Como testar

Faça uma requisição `POST` para:

`http://localhost:8080/api/transactions`

Com o cabeçalho `Content-Type: application/json` e o corpo:

```json
{
  "description": "Compra no mercado",
  "amount": 150.00,
  "category": "Alimentação",
  "type": "EXPENSE"
}
```

Uma transação válida retorna HTTP 201.

### Exemplo de erro

Se o valor for zero, a API retorna HTTP 400 com uma mensagem explicando que o valor deve ser maior que zero.

## Executar os testes

```bash
mvn test
```

## Observação

Esta é uma versão didática: as transações não são persistidas em banco de dados. O foco é demonstrar o padrão Chain of Responsibility de forma pequena e clara.
