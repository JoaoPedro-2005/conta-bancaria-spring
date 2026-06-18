# Sistema de Contas Bancarias - Spring Boot

Projeto simples baseado no exemplo do professor.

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

## Endpoints

- `POST /contas`
- `GET /contas`
- `GET /contas/{id}`
- `PUT /contas/{id}/depositar`
- `PUT /contas/{id}/sacar`
- `PUT /contas/{id}/status?ativa=false`
