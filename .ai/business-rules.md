# Business Rules – GNews Mock API

## Objetivo do Domínio
Simular o comportamento da API GNews para testes de integração.

## Entidades Principais
- Article
- Source
- Category

## Regras
- Notícias devem possuir:
  - title
  - description
  - content
  - url
  - image
  - publishedAt
  - source

## Categorias Permitidas
- general
- world
- business
- technology
- entertainment
- sports
- health
- science

## Busca
- Parâmetro `q` deve filtrar título e descrição
- Busca é case-insensitive
- Se não houver resultados, retornar lista vazia

## Paginação
- page e max configuráveis
- Valores inválidos devem ser normalizados

## API Key
- Campo obrigatório
- Apenas validada como "presente"
- Nenhuma validação real de segurança

## Erros
- Parâmetros inválidos retornam HTTP 400
- Endpoint inexistente retorna HTTP 404