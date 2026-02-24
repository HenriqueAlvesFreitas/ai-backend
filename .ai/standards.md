# Standards – Code & Style Guide

## Linguagem
- Java 17+
- Código escrito em inglês
- Comentários claros e objetivos

## Convenções
- Padrão camelCase para variáveis e métodos
- PascalCase para classes
- Nomes descritivos (evitar abreviações)

## Arquitetura de Pacotes
- controller
- service
- repository
- domain
- dto
- mapper
- exception
- config

## Boas Práticas
- Controllers não contêm regra de negócio
- Services concentram a lógica
- DTOs para entrada e saída
- Domain separado de infraestrutura
- Exceções customizadas e centralizadas
- Uso de Optional quando aplicável

## Padrões REST
- GET para leitura
- Status HTTP corretos
- Respostas JSON padronizadas