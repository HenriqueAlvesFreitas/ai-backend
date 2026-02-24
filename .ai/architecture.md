# Architecture Decisions

## Estilo Arquitetural
- Arquitetura em camadas (Layered Architecture)
- Separação clara entre:
  - API
  - Domínio
  - Infraestrutura

## Motivação
O projeto tem foco em:
- Simplicidade
- Testabilidade
- Fácil entendimento por equipes frontend e backend

## Persistência
- Dados mockados em memória ou arquivos JSON
- Nenhuma dependência externa obrigatória

## API First
- Contrato da API é prioridade
- Respostas compatíveis com a API GNews original

## Evolução
- Estrutura preparada para futura troca de mocks por banco real
- Possibilidade de versionamento da API