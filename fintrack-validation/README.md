# FinTrack API

API REST desenvolvida em Java com Spring Boot para validação de transações financeiras, utilizando o padrão de projeto **Chain of Responsibility**.

## Sobre o projeto

O FinTrack é um projeto desenvolvido com o objetivo de aplicar conceitos de programação Java, desenvolvimento de APIs REST e padrões de projeto.

A aplicação recebe informações de transações financeiras e executa uma sequência de validações antes de aceitar os dados.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Maven
- API REST
- Chain of Responsibility

## Funcionalidades

- Recebimento de transações financeiras.
- Validação de valores positivos.
- Validação de categorias.
- Validação do tipo de transação.
- Retorno de respostas HTTP de sucesso ou erro.

## Padrão de projeto: Chain of Responsibility

O padrão Chain of Responsibility permite organizar validações em uma sequência de responsabilidades.

No FinTrack, cada validador verifica uma condição específica da transação. Caso alguma validação não seja atendida, o processo é interrompido e uma resposta de erro é retornada.

Essa abordagem facilita a organização, manutenção e expansão do código.

## Endpoint

**Cadastrar e validar uma transação**

`POST /api/transactions`

Exemplo de requisição:

```json
{
  "description": "Compra no mercado",
  "amount": 150.00,
  "category": "Alimentacao",
  "type": "EXPENSE"
}
```

Tipos de transação aceitos:

- `INCOME`: Receita.
- `EXPENSE`: Despesa.

## Como executar o projeto

1. Clone o repositório:

```bash
git clone https://github.com/annaschneider-eng/fintrack-validation-api.git
```

2. Entre na pasta do projeto:

```bash
cd fintrack-validation-api
```

3. Execute a aplicação com Maven:

```bash
mvn spring-boot:run
```

4. A API estará disponível em:

`http://localhost:8080`

## Testes

A API pode ser testada utilizando ferramentas como Postman, Insomnia ou PowerShell, enviando requisições HTTP para o endpoint disponível.

Foram realizados testes com transações válidas e inválidas para verificar o funcionamento das validações.

## Objetivo de aprendizado

Este projeto representa minha prática em desenvolvimento backend com Java, aplicando conceitos de orientação a objetos, construção de APIs REST e padrões de projeto.

---

**Desenvolvido por Anna Schneider**

[GitHub](https://github.com/annaschneider-eng)