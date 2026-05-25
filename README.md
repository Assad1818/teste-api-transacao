# API de Transações

Projeto desenvolvido com Java e Spring Boot para gerenciamento de transações e cálculo de estatísticas.

## Tecnologias Utilizadas

* Java
* Spring Boot
* Maven
* REST API

## Funcionalidades

* Cadastro de transações
* Validação de dados
* Cálculo de estatísticas das transações
* Tratamento global de exceções

## Endpoints

### Criar transação

```http
POST /transacao
```

Exemplo de body:

```json
{
  "valor": 100.0,
  "dataHora": "2026-05-25T10:00:00"
}
```

---

### Buscar estatísticas

```http
GET /estatistica
```

---

### Deletar transações

```http
DELETE /transacao
```
