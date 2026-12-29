# sfz-indicadores

Sus Fila Zero - Métricas e relatórios.

## Requisitos

- Java 21
- Maven 3.6 ou superior

## Executar

```bash
mvn spring-boot:run
```

O servidor inicia na porta `8086` (`http://localhost:8086`).

## Endpoints

- `GET http://localhost:8086/health` — retorna `{"status":"UP"}` quando o servidor está disponível.
- `http://localhost:8086/swagger-ui.html` — interface interativa da documentação da API.
- `http://localhost:8086/v3/api-docs` — especificação OpenAPI em JSON.

## Organização MVC

- `controller` — endpoints HTTP.
- `service` — regras de negócio.
- `model` — modelos de resposta.

## Testes

```bash
mvn test
```
