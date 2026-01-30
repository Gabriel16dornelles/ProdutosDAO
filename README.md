# Sistema de Cadastro de Produtos - Java + JDBC

Este projeto foi desenvolvido para demonstrar na prática como funciona a arquitetura em camadas utilizando **Java** e **MySQL**, aplicando o padrão **DAO** (Data Access Object). O sistema permite ao usuário cadastrar produtos e listar os produtos armazenados em um banco de dados MySQL.

## Objetivos do Projeto

- **Separação de responsabilidades no código**: Organizar o código em camadas distintas, promovendo uma estrutura clara e modular.
- **Demonstração da comunicação entre Java e MySQL**: Mostrar como interagir com um banco de dados relacional utilizando JDBC.
- **Aplicação de boas práticas**, como:
  - **DAO (Data Access Object)**: Centralizar a lógica de acesso ao banco de dados, mantendo o código organizado.
  - **Modelo**: Usar classes modelo para representar as entidades do banco de dados.
  - **Fábrica de conexões**: Centralizar a criação e gerenciamento das conexões com o banco de dados, facilitando a manutenção.
  - **Prevenção de SQL Injection**: Utilização de **PreparedStatement** para garantir que as consultas SQL sejam seguras.

## Estrutura do Projeto

O projeto é composto por quatro classes principais, cada uma com uma responsabilidade bem definida.

### Descrição das Camadas

#### 1. **Main (aplicativo)**

- **Responsável por**:
  - Interagir com o usuário através do console.
  - Solicitar os dados dos produtos para o usuário (nome, preço, setor).
  - Chamar os métodos do **produtoDAO** para **salvar** e **listar** produtos.
  - Não contém SQL, apenas regras de fluxo de aplicação.

- **Fluxo**:
  - O usuário informa o número de produtos que deseja cadastrar.
  - O sistema coleta os dados de nome, preço e setor para cada produto.
  - Os dados são enviados para o método `cadastrar()` da classe **produtoDAO**, que insere os produtos no banco de dados.
  - Após o cadastro, o sistema exibe todos os produtos cadastrados utilizando o método `listar()`.

#### 2. **Produto (modelo)**

- **Responsável por**:
  - Representar a tabela de produtos no banco de dados.
  - A classe contém os atributos `id`, `nome`, `preco` e `setor`, que mapeiam as colunas da tabela de produtos no banco.

- **Contém**:
  - **Atributos**:
    - `id`: Identificador único do produto.
    - `nome`: Nome do produto.
    - `preco`: Preço do produto.
    - `setor`: Setor onde o produto se encaixa.
  - **Construtores**:
    - Construtor padrão (sem parâmetros).
    - Construtor para inicializar o produto sem o `id` (para produtos novos).
    - Construtor completo com `id`, `nome`, `preco` e `setor` (usado quando o produto é retornado do banco).
  - **Métodos**: Getters e setters para cada atributo.

#### 3. **ProdutoDAO (DAO)**

- **Responsável por**:
  - Executar comandos SQL para manipulação dos dados no banco de dados.
  - Realizar operações **CRUD** (Criar, Ler) para os produtos no banco.
  - Converter os dados do banco em objetos Java e vice-versa.
  
- **Métodos**:
  - **cadastrar(Produto produto)**: Insere um novo produto no banco de dados.
  - **listar()**: Retorna uma lista com todos os produtos cadastrados no banco.

- **Lógica**:
  - A classe centraliza toda a lógica de acesso ao banco de dados e executa as consultas necessárias.
  - Utiliza **PreparedStatement** para executar consultas de forma segura, evitando **SQL Injection**.

#### 4. **ConnectionFactory (configuração)**

- **Responsável por**:
  - Criar e fornecer conexões com o banco de dados MySQL.
  - Centralizar a configuração de URL, usuário e senha do banco de dados, tornando mais fácil a manutenção do código.
  
- **Função**:
  - Método `getConnection()` que estabelece e retorna uma conexão com o banco de dados.
  - Facilita a manutenção e evita repetição de código em outras classes que precisam de acesso ao banco.

## Importância do Padrão DAO

O **padrão DAO** (Data Access Object) é uma prática fundamental para separar as responsabilidades no código e tornar o sistema mais robusto. Ele é importante porque:

- **Separa regras de negócio do acesso ao banco de dados**: O DAO centraliza o código de acesso aos dados, deixando a lógica de negócio nas camadas superiores.
- **Facilita os testes unitários**: Com o código de acesso ao banco isolado, fica mais fácil escrever testes para as regras de negócio.
- **Permite trocar o banco de dados** sem alterar o restante do sistema: Se o banco de dados precisar ser alterado, é possível modificar apenas o DAO, sem impactar o restante da aplicação.
- **Torna o código mais organizado e profissional**: A separação clara de responsabilidades torna o código mais fácil de entender e manter.
- **Extremamente utilizado no mercado de trabalho**: O padrão DAO é amplamente adotado em projetos empresariais por sua eficiência e escalabilidade.

## Foto da estrutura

<img width="234" height="181" alt="image" src="https://github.com/user-attachments/assets/29abeb3f-4702-49f3-9d73-ca37458e29a9" />

 

## Fluxo de Execução

1. **Início**:
   - O programa solicita ao usuário a quantidade de produtos a serem cadastrados.
   
2. **Cadastro de Produtos**:
   - Para cada produto, o sistema pede:
     - Nome do produto.
     - Preço do produto.
     - Setor do produto.
   - Os dados são passados para o método `cadastrar()` do **produtoDAO**, que realiza a inserção no banco de dados.
   
3. **Listagem de Produtos**:
   - Após o cadastro, o sistema chama o método `listar()` do **produtoDAO** para recuperar todos os produtos cadastrados e os exibe no console.
