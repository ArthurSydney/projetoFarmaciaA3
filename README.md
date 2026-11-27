# Sistema de Farmácia (A3)

Sistema de linha de comando em **Java** para gerenciar uma farmácia: cadastro de medicamentos e funcionários, controle de estoque e registro de vendas no caixa. Os dados ficam em um banco **MySQL**.

Projeto acadêmico desenvolvido no 1º semestre de 2025 (Análise e Desenvolvimento de Sistemas, Uniube).

## Funcionalidades

**Acesso com dois perfis (login por usuário e senha)**
- **Administrador:** administra funcionários e também acessa o sistema da farmácia.
- **Funcionário:** acessa medicamentos e o caixa.

**Funcionários** (somente administrador)
- Adicionar, atualizar, listar e remover funcionários.

**Medicamentos**
- Adicionar, atualizar, listar e remover medicamentos.
- Cada medicamento guarda nome comercial, princípio ativo, fabricante, formato, tarja, lote, valor de custo, preço de venda, quantidade em estoque, estoque mínimo e data de validade.

**Caixa (vendas)**
- Carrinho de compra: adicionar, atualizar, listar e remover itens.
- A quantidade de cada item é validada contra o estoque disponível.
- Escolha da forma de pagamento (crédito, débito, Pix ou dinheiro) e confirmação.
- Ao finalizar a compra, o estoque é atualizado e a venda é registrada com data, itens e valor total.
- Listar e remover vendas.

## Tecnologias

- Java
- MySQL
- JDBC (MySQL Connector/J 8.0.25)
- IntelliJ IDEA

## Arquitetura

O projeto segue uma organização em camadas, parecida com o padrão MVC:

```
src/
├── model/         # Entidades: Medicamento, Funcionario, Venda, ItemVenda
├── controller/    # Acesso ao banco (CRUD): ControllerMedicamento,
│                  #   ControllerFuncionario, ControllerVenda
├── connection/    # ConexaoMySQL: abre a conexão com o banco via JDBC
└── view/          # Menu: interface de console (login e menus)
```

- As consultas usam `PreparedStatement` com parâmetros, o que evita SQL Injection.
- O ponto de entrada do programa é `view.Menu` (método `main`).

## Banco de dados

Banco: `projeto_farmacia`, com as tabelas `Medicamento`, `Funcionario` e `Venda`.

| Tabela | Colunas |
| --- | --- |
| Medicamento | idMedicamento, nomeComercial, principioAtivo, fabricante, formato, tarja, numeroLote, valorCusto, precoVenda, quantidadeEstoque, estoqueMinimo, dataValidade |
| Funcionario | idFuncionario, cpfFuncionario, nomeCompleto, genero, email, salario, diasTrabalhados, numeroCRF, isAdministrador |
| Venda | idVenda, dataVenda, itens, valorTotal |

## Como rodar

1. Instale o **JDK** e o **MySQL**.
2. Crie o banco `projeto_farmacia` e as tabelas acima.
3. Baixe o **MySQL Connector/J 8.0.25** e adicione o `.jar` às bibliotecas do projeto.
4. Em `src/connection/ConexaoMySQL.java`, ajuste o servidor, o usuário e a senha do seu MySQL.
5. Execute a classe `view.Menu`.

Para testar apenas a conexão com o banco, execute `view.TesteConexaoMySQL`.

## Limitações e próximos passos

Por ser um projeto acadêmico, há pontos que eu melhoraria:

- [ ] Autenticação: hoje o login usa usuários e senhas fixos no código. O ideal é validar contra a tabela de funcionários, com senha criptografada (hash).
- [ ] Configuração do banco: mover as credenciais para um arquivo de configuração ou variáveis de ambiente.
- [ ] Vendas: os itens de cada venda ficam em um campo de texto. O modelo mais correto seria uma tabela `ItemVenda` relacionada a `Venda`.
- [ ] Transações: a baixa de estoque e o registro da venda deveriam ocorrer na mesma transação.
- [ ] Alertas de estoque mínimo e de medicamentos próximos do vencimento.
- [ ] Testes automatizados e uso de uma ferramenta de build (Maven ou Gradle).

## Autores

- **Arthur Sydney** · [GitHub](https://github.com/ArthurSydney) · [LinkedIn](https://www.linkedin.com/in/arthur-sydney/)
- **Marcelo Braga Moraes**
- **Gabriel Fulgêncio Rabelo**
- **Pablo Geovane Ribeiro**
