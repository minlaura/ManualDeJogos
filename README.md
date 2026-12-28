# Manual de Jogos

Projeto de estudo em **Java 26** que simula uma loja de jogos digitais, com catálogo, usuários, carrinho, biblioteca, favoritos e DLCs. Desenvolvido incrementalmente para praticar programação orientada a objetos, regras de negócio, Collections, Streams, exceções e testes automatizados.

## O que o projeto faz

- Cadastro de jogos e DLCs com proteção contra IDs duplicados.
- Busca por ID, nome, gênero e faixa de preço; consulta aos produtos mais baratos, incluindo empates.
- Carrinho de compras sem itens repetidos, saldo validado, biblioteca e favoritos.
- Compra validada por saldo, classificação indicativa e dependência de jogo base; produtos já adquiridos não podem ser comprados novamente.
- Cálculo polimórfico de preços e descontos, com preço não negativo e desconto de 0 a 100%.

As regras de compra são verificadas antes de alterar saldo ou biblioteca, evitando compras parcialmente concluídas. A demonstração em terminal apresenta consultas, favoritos e uma compra de jogo com DLC.

## Como executar

Requisitos: JDK 26 e Maven compatível com o JDK.

```bash
git clone https://github.com/minlaura/ManualDeJogos.git
cd ManualDeJogos
mvn clean package
java -jar target/manual-de-jogos-1.0-SNAPSHOT.jar
```

No IntelliJ IDEA, abra o projeto pelo `pom.xml`, selecione o JDK 26 e execute `manualdejogos.Main`.

Para executar apenas os testes:

```bash
mvn test
```

## Organização

```text
ManualDeJogos/
├── docs/
│   └── arquitetura.md
├── src/
│   ├── main/java/manualdejogos/
│   │   ├── Main.java
│   │   ├── demo/           # Dados de exemplo e demonstração no terminal
│   │   ├── model/          # Entidades, interfaces e regras de negócio
│   │   └── exception/      # Exceções de domínio
│   └── test/java/manualdejogos/model/
├── pom.xml
└── README.md
```

| Classe | Responsabilidade |
| --- | --- |
| `Loja` | Cadastro, consultas e filtros do catálogo |
| `Usuario` | Saldo, carrinho, biblioteca, favoritos e validação da compra |
| `ProdutoDigital` | Abstração comum, identidade por ID e contrato de preço |
| `Jogo` e `DLC` | Regras específicas de produto e desconto |
| `DemonstracaoLoja` | Exemplo de uso no terminal, separado do domínio |

Leia a [documentação de arquitetura e decisões](docs/arquitetura.md) para conhecer a implementação, os exemplos de Streams e as regras de negócio em detalhes.

## Testes

Os testes com JUnit 5 cobrem consultas do catálogo, IDs duplicados, igualdade por ID, favoritos, avaliação, compra de DLC, saldo e idade insuficientes, depósitos inválidos, compra duplicada e limites de preço e desconto. Também verificam que uma compra inválida não altera saldo nem biblioteca.

## Evolução do projeto

A implementação evoluiu em pequenas etapas, registradas no histórico:

- [Migração para Maven](https://github.com/minlaura/ManualDeJogos/commit/d3f37f5fdfa0d130a312e337c8b2a246d761009e).
- [Configuração de JAR executável](https://github.com/minlaura/ManualDeJogos/commit/ad0b53a99ca8d875d1f987975ae290e1ff4e570e).
- [Igualdade de produtos por ID e testes](https://github.com/minlaura/ManualDeJogos/commit/eabaca7c82ebbf4167bc58c79256047e80bfa781).
- [Proteção contra cadastro duplicado e testes](https://github.com/minlaura/ManualDeJogos/commit/b580429ae238c32d93b928d4429e10c6f57a4bc3).

## Próximos passos

Aprimorar os filtros e consultas, ampliar os testes e estudar histórico de compras e persistência de dados. O projeto permanece uma aplicação Java de terminal, sem exigir servidor ou banco de dados.
