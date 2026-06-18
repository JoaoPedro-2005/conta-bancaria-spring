# Sistema de Gestão de Contas Bancárias

Projeto desenvolvido em Java com Spring Boot para gerenciar contas bancárias.

## Tecnologias usadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven

## Funcionalidades

- Criar conta bancária
- Listar contas
- Buscar conta por ID
- Depositar valor
- Sacar valor
- Ativar ou desativar conta

## Endpoints

POST /contas  
GET /contas  
GET /contas/{id}  
PUT /contas/{id}/depositar  
PUT /contas/{id}/sacar  
PUT /contas/{id}/status?ativa=false

## Como rodar

No terminal, dentro da pasta do projeto:

```bash

./mvnw spring-boot:run

```

No Windows, pode usar:

```bash

mvnw.cmd spring-boot:run

```

## H2 Console

Acesse:

http://localhost:8080/h2

Dados:


- JDBC URL: `jdbc:h2:mem:meubanco`

- User: `sa`

- Password: deixar em branco

Consulta:

```sql

SELECT * FROM CONTA_BANCARIA;

```
