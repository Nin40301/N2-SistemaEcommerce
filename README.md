# SistemaEcommerce

Sistema de e-commerce em console, em Java, com persistência em MySQL. Projeto da disciplina de Programação Orientada a Objetos.

## O que faz

Menu em console para gerenciar produtos de um e-commerce:

1. **Listar produtos** — busca todos os produtos do banco e exibe id, nome, preço e estoque em tabela.
2. **Adicionar produto ao carrinho** — prevista no menu, ainda sem implementação.
3. **Ver carrinho** — prevista no menu, ainda sem implementação.
4. **Remover produto do carrinho** — prevista no menu, ainda sem implementação.
5. **Finalizar compra** — prevista no menu, ainda sem implementação.

Estado atual: só a listagem de produtos funciona. As demais opções do menu existem, mas não fazem nada.

## Stack

- **Java 21**
- **Maven**
- **MySQL** (conector JDBC 8.0.28)

## Estrutura

```
SistemaEcommerce/
└── src/main/java/ucb/poo/
    ├── model/
    │   └── Produto.java            # Entidade produto (id, nome, preço, estoque)
    ├── dao/
    │   ├── InterfaceConexao.java   # Contrato de conexão
    │   └── ConexaoMysql.java       # Conexão JDBC com o MySQL
    ├── control/
    │   └── PersistenciaProduto.java # Consultas de produto no banco
    └── view/
        └── ClassePrincipalMain.java # Menu em console (ponto de entrada)
```

## Como executar

Pré-requisito: MySQL rodando localmente, com um banco chamado `ecommerce` e a tabela de produtos criada. A conexão (host, banco, usuário e senha) é configurada na classe `ucb.poo.dao.ConexaoMysql` — ajuste para o seu MySQL local.

```bash
mvn compile exec:java
```

## Licença

Projeto acadêmico, sem licença definida.
