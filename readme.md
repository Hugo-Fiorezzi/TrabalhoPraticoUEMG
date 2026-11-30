# Sistema de Cadastro de Pessoas, Produtos e Vendas (Trabalho Prático UEMG)

Feito por:

Hugo de Lima Fiorezzi - Banco de Dados, Classes produto e venda, gitignore e correção de bugs.

Pedro Angelo de Melo - Tela de cadastro de produtos, correção de bugs e link com classes.

Maria Eduarda Alves Duarte - Tela de vendas, tratamento de UI e correção de bugs para melhor funcionalidade. 

---

## Visão Geral

O sistema utiliza interface MDI (*Multiple Document Interface*) baseada em `JFrame` + `JDesktopPane` e janelas internas (`JInternalFrame`), seguindo separação entre classes de modelo, camada de acesso a dados (padrão DAO com `PreparedStatement`) e telas Swing.

Na inicialização, a aplicação verifica automaticamente se o banco `cadastro_pessoa` existe no servidor MySQL local e executa o script `banco_dados.sql` caso ainda não tenha sido criado.

---

## Tecnologias Utilizadas

| Tecnologia / Componente | Versão / Detalhe |
| :--- | :--- |
| Linguagem | Java (JDK 18) |
| Interface Gráfica | Java Swing (`JFrame`, `JInternalFrame`, `JDesktopPane`) |
| Banco de Dados | MySQL (porta padrão `3306`) |
| Driver JDBC | `mysql-connector-java-8.0.11.jar` |
| Build / IDE | Apache Ant (`build.xml`) / Apache NetBeans |

---

## Funcionalidades

### 1. Cadastro de Pessoas Físicas e Jurídicas
- **Acesso:** `Arquivo → Pessoa física` e `Arquivo → Pessoa jurídica`
- Inserção, atualização, exclusão e navegação entre registros de **Pessoa Física** (nome, endereço, e-mail e CPF) e **Pessoa Jurídica** (nome, endereço, e-mail, CNPJ e nome fantasia).
- Modelagem orientada a objetos com herança (`Pessoa` abstrata estendida por `PessoaFisica` e `PessoaJuridica`).
- **Integridade referencial:** impede a exclusão de uma Pessoa Jurídica que seja fornecedora de produtos cadastrados ou de uma Pessoa Física vinculada a vendas registradas.
- **Listagem geral:** `Listar → Listar pessoa` exibe todas as pessoas cadastradas no banco.

### 2. Cadastro de Produtos
- **Acesso:** `Arquivo → Produtos` (`TelaCadProduto`)
- CRUD completo de produtos com **nome**, **preço**, **estoque** e **fornecedor** (selecionado exclusivamente entre Pessoas Jurídicas já cadastradas).
- Tabela interativa (`ID`, `Nome`, `Preço`, `Estoque`, `Fornecedor`) com seleção por clique, navegação pelos botões `◀` e `▶`, botão `Novo` para limpar o formulário e `Listar` para visualização completa.
- **Validações:**
  - Campos obrigatórios preenchidos e fornecedor selecionado.
  - Preço maior que zero (aceita vírgula ou ponto decimal).
  - Estoque inteiro maior ou igual a zero.
  - Bloqueio de exclusão para produtos que já constam em vendas registradas.

### 3. Registro e Listagem de Vendas
- **Acesso:** `Arquivo → Vendas` (`TelaVenda`) e `Listar → Listar vendas`
- Seleção de cliente (**Pessoa Física**) e adição de um ou mais itens com produto, quantidade e valor unitário (preenchido automaticamente com o preço do produto e editável antes de adicionar).
- Exibição do estoque atual de cada produto na seleção e cálculo dinâmico de subtotais e do valor total da venda.
- Remoção de itens antes da finalização.
- **Controle de estoque e transação:**
  - Validação imediata na tela considerando a soma das quantidades do mesmo produto já inseridas na venda atual.
  - Persistência atômica no `VendaDAO.inserir` utilizando `setAutoCommit(false)`, `commit()` e `rollback()` em caso de falha ou estoque insuficiente (`UPDATE produto SET estoque = estoque - ? WHERE id = ? AND estoque >= ?`), garantindo que nenhuma venda seja gravada parcialmente.
- **Consulta de vendas:** `Listar → Listar vendas` exibe todas as vendas com número, data/hora (`dd/MM/yyyy HH:mm`), cliente, itens vendidos e total calculado diretamente no banco (`VendaDAO.calcularTotal`).

---

## Arquitetura e Estrutura do Projeto

```text
TrabalhoPraticoUEMG/
├── banco_dados.sql                       # Script de criação do banco, tabelas, restrições e dados iniciais
├── build.xml                             # Configuração de build Apache Ant
├── manifest.mf                           # Manifesto do projeto
├── mysql-connector-java-8.0.11.jar       # Driver JDBC MySQL
├── nbproject/                            # Metadados do projeto NetBeans
└── src/
    ├── lib/
    │   └── mysql-connector-java-8.0.11.jar
    └── cadastropessoa/
        ├── CadastroPessoa.java           # Ponto de entrada (main): inicializa o banco e abre a TelaPrincipal
        ├── Conexao.java                  # Conexão JDBC, teste de conexão e criação automática da base
        ├── Pessoa.java                   # Classe abstrata base de modelo
        ├── PessoaFisica.java             # Modelo de cliente (PF)
        ├── PessoaJuridica.java           # Modelo de fornecedor (PJ)
        ├── Produto.java                  # Modelo de produto com referência a PessoaJuridica (fornecedor)
        ├── Venda.java                    # Modelo de venda com PessoaFisica (cliente) e List<ItemVenda>
        ├── ItemVenda.java                # Modelo de item de venda com Produto, quantidade e valor unitário
        ├── PessoaDAO.java                # Persistência de Pessoa, PessoaFisica e PessoaJuridica
        ├── ProdutoDAO.java               # Persistência de Produto com JOIN para fornecedor
        ├── VendaDAO.java                 # Persistência transacional de Venda/ItemVenda, baixa de estoque e totais
        ├── TelaPrincipal.java/.form      # Janela principal MDI e menus
        ├── TelaCadPessoaFisica.java/.form
        ├── TelaCadPessoaJuridica.java/.form
        ├── TelaCadProduto.java/.form     # Tela interna de cadastro de produtos
        └── TelaVenda.java/.form          # Tela interna de registro de vendas
```

---

## Modelo de Banco de Dados

O script `banco_dados.sql` cria o banco `cadastro_pessoa` com seis tabelas relacionadas:

| Tabela | Colunas Principais | Relacionamentos e Restrições |
| :--- | :--- | :--- |
| `pessoa` | `id` (PK), `nome`, `endereco`, `email` | Tabela base para PF e PJ |
| `pessoa_fisica` | `pessoa_id` (PK/FK), `cpf` | `FK → pessoa(id)` com `ON DELETE CASCADE` |
| `pessoa_juridica` | `pessoa_id` (PK/FK), `cnpj`, `nome_fantasia` | `FK → pessoa(id)` com `ON DELETE CASCADE` |
| `produto` | `id` (PK), `nome`, `preco`, `estoque`, `fornecedor_id` (FK) | `FK → pessoa_juridica(pessoa_id)`, `CHECK (preco > 0)`, `CHECK (estoque >= 0)` |
| `venda` | `id` (PK), `data_venda`, `cliente_id` (FK) | `FK → pessoa_fisica(pessoa_id)` |
| `item_venda` | `id` (PK), `venda_id` (FK), `produto_id` (FK), `quantidade`, `valor_unitario` | `FK → venda(id) ON DELETE CASCADE`, `FK → produto(id)`, `CHECK (quantidade > 0)` |

Todas as consultas e alterações SQL na camada DAO utilizam `PreparedStatement` com placeholders (`?`), evitando SQL Injection, e gerenciam conexões/statements com `try-with-resources`.

---

## Pré-requisitos e Execução

### Pré-requisitos
- **JDK 18** (ou compatível configurado no NetBeans)
- **MySQL Server** em execução em `localhost:3306`
- **Apache NetBeans** (recomendado para abrir e executar o projeto)

### Configuração da Conexão
Por padrão, a classe `Conexao.java` conecta-se com:

```java
URL  = "jdbc:mysql://localhost:3306/cadastro_pessoa"
USER = "root"
PASS = ""
```

Caso seu MySQL utilize outro usuário, senha ou porta, ajuste as constantes em `src/cadastropessoa/Conexao.java` antes de executar.

### Como Executar
1. Inicie o serviço do **MySQL** na sua máquina.
2. Abra o projeto no **NetBeans** (`File → Open Project...`) selecionando a pasta raiz do repositório.
3. Verifique nas propriedades do projeto (`Libraries`) se `mysql-connector-java-8.0.11.jar` está vinculado ao classpath.
4. Execute a classe principal `cadastropessoa.CadastroPessoa` (`F6`).
5. Na primeira execução, a base `cadastro_pessoa` será criada automaticamente a partir de `banco_dados.sql` (com registros iniciais de teste para PF e PJ).

---

## Fluxo Básico de Uso

1. **Cadastre ou utilize uma Pessoa Jurídica** (`Arquivo → Pessoa jurídica`) para atuar como fornecedor.
2. **Cadastre ou utilize uma Pessoa Física** (`Arquivo → Pessoa física`) para atuar como cliente.
3. **Cadastre produtos** (`Arquivo → Produtos`) vinculando-os a um fornecedor e definindo preço e estoque inicial.
4. **Registre uma venda** (`Arquivo → Vendas`) escolhendo o cliente, adicionando os produtos desejados e clicando em **Finalizar venda** — o estoque será atualizado automaticamente.
5. **Consulte o histórico** em `Listar → Listar vendas` ou `Listar → Listar pessoa`.
