# Vista Comercial — API de Relatórios

> **Projeto demonstrativo de portfólio com dados fictícios.** Não representa um relatório ou sistema entregue a um cliente real.

API para consultar vendas faturadas, calcular indicadores e exportar relatórios em PDF e CSV. O projeto demonstra geração real de documentos com JasperReports, filtros por período e categoria, tratamento de erros e testes de conteúdo.

## Funcionalidades

- Consulta de vendas por período e categoria.
- Exclusão de vendas canceladas dos indicadores.
- Quantidade de vendas, valor total e ticket médio.
- PDF gerado com template JRXML próprio.
- CSV em UTF-8 com separador compatível com Excel em português.
- Autenticação HTTP Basic e documentação OpenAPI.
- Dados fictícios para demonstração imediata.

## Stack

Java 21, Spring Boot 3.5, Spring Data JPA, Spring Security, PostgreSQL, Flyway, JasperReports, SpringDoc OpenAPI, JUnit e Docker.

## Executar com Docker

```bash
docker compose up --build
```

- Swagger: `http://localhost:8080/swagger-ui.html`
- Usuário local: `admin`
- Senha local: `admin123`

As credenciais padrão servem apenas para demonstração local. Use `.env.example` para personalizá-las.

## Exemplos

Período disponível nos dados fictícios: janeiro a dezembro de 2026.

```bash
# Resumo executivo
curl -u admin:admin123 "http://localhost:8080/api/relatorios/vendas/resumo?inicio=2026-01-01&fim=2026-12-31"

# PDF filtrado por categoria
curl -u admin:admin123 -o relatorio.pdf "http://localhost:8080/api/relatorios/vendas/pdf?inicio=2026-01-01&fim=2026-12-31&categoria=Equipamentos"

# Exportação CSV
curl -u admin:admin123 -o vendas.csv "http://localhost:8080/api/relatorios/vendas/csv?inicio=2026-01-01&fim=2026-12-31"
```

## Executar localmente

```bash
docker compose up -d postgres
# Windows
mvnw.cmd spring-boot:run
# Linux/macOS
sh mvnw spring-boot:run
```

## Testes

```bash
mvnw.cmd test
```

Os testes cobrem autenticação, filtros, cálculo do resumo, exclusão de cancelamentos, período inválido, CSV e geração de um PDF real com assinatura `%PDF`.

## Endpoints

| Método | Endpoint | Retorno |
|---|---|---|
| GET | `/api/relatorios/vendas/resumo` | JSON com indicadores |
| GET | `/api/relatorios/vendas/pdf` | `application/pdf` |
| GET | `/api/relatorios/vendas/csv` | `text/csv` |

Parâmetros obrigatórios: `inicio` e `fim` no formato `yyyy-MM-dd`. Parâmetro opcional: `categoria`.

## Estrutura do relatório

O PDF apresenta período, categoria, total faturado, ticket médio, quantidade de vendas e uma tabela com pedido, data, cliente, vendedor, categoria e valor. O template está em `src/main/resources/reports/relatorio-vendas.jrxml`.

## Limites da demonstração

- O template é compilado na geração para facilitar estudos; uma versão otimizada pode usar template pré-compilado e cache.
- Não há agendamento de relatórios, envio por e-mail ou armazenamento de histórico.
- Em produção, relatórios extensos devem ser paginados ou processados assincronamente.

## Autor

Desenvolvido por [Deiverson Amorim](https://github.com/Sana-Dev-X) como demonstração técnica de Java, Spring Boot e JasperReports.
