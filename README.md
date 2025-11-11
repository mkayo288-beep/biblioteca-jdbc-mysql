# Sistema de Biblioteca com JDBC

Sistema completo de gerenciamento de biblioteca desenvolvido em Java com JDBC e MySQL, implementando operações CRUD para todas as entidades.

## 📋 Descrição do Projeto

Este projeto implementa um sistema de biblioteca com as seguintes funcionalidades:

- Gerenciamento de **Categorias** de livros
- Cadastro de **Autores**
- Controle de **Livros** com quantidade disponível
- Registro de **Usuários** da biblioteca
- Controle de **Empréstimos** com status e datas

## 🗄️ Estrutura do Banco de Dados

O sistema utiliza **5 entidades principais** com os seguintes relacionamentos:

### Entidades

1. **Categoria**
   - `id_categoria` (PK)
   - `nome`
   - `descricao`

2. **Autor**
   - `id_autor` (PK)
   - `nome`
   - `nacionalidade`
   - `data_nascimento`

3. **Livro**
   - `id_livro` (PK)
   - `titulo`
   - `isbn`
   - `ano_publicacao`
   - `quantidade_total`
   - `quantidade_disponivel`
   - `id_categoria` (FK)
   - `id_autor` (FK)

4. **Usuario**
   - `id_usuario` (PK)
   - `nome`
   - `cpf` (UNIQUE)
   - `email`
   - `telefone`
   - `data_cadastro`

5. **Emprestimo**
   - `id_emprestimo` (PK)
   - `id_livro` (FK)
   - `id_usuario` (FK)
   - `data_emprestimo`
   - `data_devolucao_prevista`
   - `data_devolucao_real`
   - `status` (ATIVO, DEVOLVIDO, ATRASADO)

### Relacionamentos

- Categoria **1:N** Livro
- Autor **1:N** Livro
- Livro **1:N** Emprestimo
- Usuario **1:N** Emprestimo

## 🏗️ Estrutura do Projeto

```
biblioteca-jdbc/
├── src/
│   ├── config/
│   │   └── DatabaseConnection.java    # Gerenciamento de conexão com BD
│   ├── model/
│   │   ├── Categoria.java             # Entidade Categoria
│   │   ├── Autor.java                 # Entidade Autor
│   │   ├── Livro.java                 # Entidade Livro
│   │   ├── Usuario.java               # Entidade Usuario
│   │   └── Emprestimo.java            # Entidade Emprestimo
│   ├── dao/
│   │   ├── CategoriaDAO.java          # CRUD de Categoria
│   │   ├── AutorDAO.java              # CRUD de Autor
│   │   ├── LivroDAO.java              # CRUD de Livro
│   │   ├── UsuarioDAO.java            # CRUD de Usuario
│   │   └── EmprestimoDAO.java         # CRUD de Emprestimo
│   └── main/
│       └── Main.java                  # Classe principal com exemplos
├── sql/
│   ├── schema.sql                     # Estrutura das tabelas
│   └── dados_exemplo.sql              # Dados de exemplo para testes
├── lib/
│   └── mysql-connector-java.jar       # Driver JDBC do MySQL
└── README.md                          # Este arquivo
```

## 🚀 Operações CRUD Implementadas

Todas as 5 entidades possuem as seguintes operações:

### CREATE (Inserir)
- Insere novos registros no banco de dados
- Retorna o ID gerado automaticamente

### READ (Buscar/Listar)
- Busca por ID
- Lista todos os registros
- Métodos adicionais específicos (ex: buscar usuário por CPF)

### UPDATE (Atualizar)
- Atualiza registros existentes
- Retorna sucesso ou falha da operação

### DELETE (Excluir)
- Remove registros do banco de dados
- Respeita integridade referencial

## 🔧 Configuração e Instalação

### Pré-requisitos

- **Java JDK 8+** instalado
- **MySQL Server** instalado e rodando
- **MySQL Connector/J** (driver JDBC)

### Passo 1: Configurar o Banco de Dados

1. Execute o script de criação das tabelas:
```bash
mysql -u root -p < sql/schema.sql
```

2. (Opcional) Insira dados de exemplo:
```bash
mysql -u root -p < sql/dados_exemplo.sql
```

### Passo 2: Configurar a Conexão

Edite o arquivo `src/config/DatabaseConnection.java` e ajuste as credenciais:

```java
private static final String URL = "jdbc:mysql://localhost:3306/biblioteca_db";
private static final String USER = "root";
private static final String PASSWORD = "sua_senha_aqui";
```

### Passo 3: Adicionar o Driver JDBC

1. Baixe o MySQL Connector/J em: https://dev.mysql.com/downloads/connector/j/
2. Coloque o arquivo `.jar` na pasta `lib/`

### Passo 4: Compilar o Projeto

```bash
# Compilar todas as classes
javac -cp ".:lib/mysql-connector-java.jar" -d bin src/**/*.java

# No Windows, use ponto e vírgula:
javac -cp ".;lib/mysql-connector-java.jar" -d bin src/**/*.java
```

### Passo 5: Executar o Projeto

```bash
# Executar a classe Main
java -cp "bin:lib/mysql-connector-java.jar" main.Main

# No Windows:
java -cp "bin;lib/mysql-connector-java.jar" main.Main
```

## 💡 Exemplos de Uso

### Inserir uma Categoria

```java
CategoriaDAO categoriaDAO = new CategoriaDAO();
Categoria categoria = new Categoria("Ficção Científica", "Livros de ficção científica");
categoriaDAO.inserir(categoria);
```

### Buscar um Livro por ID

```java
LivroDAO livroDAO = new LivroDAO();
Livro livro = livroDAO.buscarPorId(1);
System.out.println(livro.getTitulo());
```

### Listar Todos os Usuários

```java
UsuarioDAO usuarioDAO = new UsuarioDAO();
List<Usuario> usuarios = usuarioDAO.listarTodos();
for (Usuario usuario : usuarios) {
    System.out.println(usuario.getNome());
}
```

### Atualizar um Empréstimo

```java
EmprestimoDAO emprestimoDAO = new EmprestimoDAO();
Emprestimo emprestimo = emprestimoDAO.buscarPorId(1);
emprestimo.setStatus("DEVOLVIDO");
emprestimo.setDataDevolucaoReal(LocalDate.now());
emprestimoDAO.atualizar(emprestimo);
```

### Excluir um Autor

```java
AutorDAO autorDAO = new AutorDAO();
autorDAO.excluir(5);
```

## 📊 Diagrama de Relacionamentos

```
┌─────────────┐
│  Categoria  │
└──────┬──────┘
       │ 1:N
       │
┌──────▼──────┐      ┌─────────┐
│    Livro    │◄─────┤  Autor  │
└──────┬──────┘ N:1  └─────────┘
       │ 1:N
       │
┌──────▼──────────┐
│   Emprestimo    │
└──────┬──────────┘
       │ N:1
       │
┌──────▼──────┐
│   Usuario   │
└─────────────┘
```

## 🛠️ Tecnologias Utilizadas

- **Java** - Linguagem de programação
- **JDBC** - Java Database Connectivity
- **MySQL** - Sistema de gerenciamento de banco de dados
- **MySQL Connector/J** - Driver JDBC para MySQL

## 📝 Padrões de Projeto

- **DAO (Data Access Object)** - Separação da lógica de acesso a dados
- **Model** - Representação das entidades do banco
- **Singleton** - Gerenciamento de conexão com banco de dados

## 🔒 Integridade Referencial

O banco de dados possui constraints de integridade referencial:

- Foreign Keys com `ON DELETE RESTRICT` e `ON UPDATE CASCADE`
- Unique constraints em campos como CPF e ISBN
- Check constraints para validação de quantidades

## 📄 Licença

Este projeto foi desenvolvido para fins educacionais.

## 👨‍💻 Autor

Sistema de Biblioteca com JDBC - Projeto Acadêmico

---

**Nota**: Lembre-se de ajustar as configurações de conexão com o banco de dados antes de executar o projeto!
