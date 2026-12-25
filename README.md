# Vendas de Automóveis — API Spring Boot

API REST para cadastro de marcas e carros à venda, com Spring Boot 4.2, Java 25 e PostgreSQL.

## Modelo

- **Marca**: `nome`, `anoFundacao`, `modelos` (lista de nomes de modelos)
- **Carro**: `marca` (relacionamento com Marca), `modelo`, `anoFabricacao`, `nomeProprietarioAnterior`, `precoVenda`

Regras: o modelo do carro deve estar na lista de modelos da marca (se a lista não estiver vazia), o ano de fabricação não pode ser anterior à fundação da marca, e uma marca com carros não pode ser removida.

## Como executar

1. Crie o banco: `createdb -U postgres vendas_automoveis`
2. Ajuste as credenciais em `src/main/resources/application.properties` ou use as variáveis `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` (e `SERVER_PORT`, padrão 8080).
3. `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`)

As tabelas são criadas automaticamente (`ddl-auto=update`). Os testes usam H2 em memória: `./mvnw test`.

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| GET/POST | `/api/marcas` | Lista / cria marcas |
| GET/PUT/DELETE | `/api/marcas/{id}` | Busca / atualiza / remove marca |
| GET/POST | `/api/carros` | Lista (filtro opcional `?marcaId=`) / cria carros |
| GET/PUT/DELETE | `/api/carros/{id}` | Busca / atualiza / remove carro |

Exemplo:

```bash
curl -X POST localhost:8080/api/marcas -H "Content-Type: application/json" \
  -d '{"nome":"Fiat","anoFundacao":1899,"modelos":["Uno","Argo"]}'

curl -X POST localhost:8080/api/carros -H "Content-Type: application/json" \
  -d '{"marcaId":1,"modelo":"Uno","anoFabricacao":2015,"nomeProprietarioAnterior":"Maria","precoVenda":32000}'
```
