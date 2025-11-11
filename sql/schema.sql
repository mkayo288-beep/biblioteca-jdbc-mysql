-- ============================================
-- Sistema de Biblioteca - Estrutura do Banco
-- ============================================

-- Criação do banco de dados
CREATE DATABASE IF NOT EXISTS biblioteca_db;
USE biblioteca_db;

-- ============================================
-- Tabela: Categoria
-- ============================================
CREATE TABLE IF NOT EXISTS categoria (
    id_categoria INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao TEXT,
    UNIQUE KEY uk_categoria_nome (nome)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- Tabela: Autor
-- ============================================
CREATE TABLE IF NOT EXISTS autor (
    id_autor INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(200) NOT NULL,
    nacionalidade VARCHAR(100),
    data_nascimento DATE,
    INDEX idx_autor_nome (nome)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- Tabela: Livro
-- ============================================
CREATE TABLE IF NOT EXISTS livro (
    id_livro INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    isbn VARCHAR(20),
    ano_publicacao INT,
    quantidade_total INT NOT NULL DEFAULT 1,
    quantidade_disponivel INT NOT NULL DEFAULT 1,
    id_categoria INT NOT NULL,
    id_autor INT NOT NULL,
    UNIQUE KEY uk_livro_isbn (isbn),
    INDEX idx_livro_titulo (titulo),
    CONSTRAINT fk_livro_categoria FOREIGN KEY (id_categoria) 
        REFERENCES categoria(id_categoria) ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT fk_livro_autor FOREIGN KEY (id_autor) 
        REFERENCES autor(id_autor) ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT chk_quantidade CHECK (quantidade_disponivel >= 0 AND quantidade_disponivel <= quantidade_total)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- Tabela: Usuario
-- ============================================
CREATE TABLE IF NOT EXISTS usuario (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(200) NOT NULL,
    cpf VARCHAR(14) NOT NULL,
    email VARCHAR(150),
    telefone VARCHAR(20),
    data_cadastro DATE NOT NULL,
    UNIQUE KEY uk_usuario_cpf (cpf),
    INDEX idx_usuario_nome (nome)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- Tabela: Emprestimo
-- ============================================
CREATE TABLE IF NOT EXISTS emprestimo (
    id_emprestimo INT AUTO_INCREMENT PRIMARY KEY,
    id_livro INT NOT NULL,
    id_usuario INT NOT NULL,
    data_emprestimo DATE NOT NULL,
    data_devolucao_prevista DATE NOT NULL,
    data_devolucao_real DATE,
    status ENUM('ATIVO', 'DEVOLVIDO', 'ATRASADO') NOT NULL DEFAULT 'ATIVO',
    INDEX idx_emprestimo_status (status),
    INDEX idx_emprestimo_data (data_emprestimo),
    CONSTRAINT fk_emprestimo_livro FOREIGN KEY (id_livro) 
        REFERENCES livro(id_livro) ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT fk_emprestimo_usuario FOREIGN KEY (id_usuario) 
        REFERENCES usuario(id_usuario) ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ============================================
-- Views úteis
-- ============================================

-- View: Livros com informações completas
CREATE OR REPLACE VIEW vw_livros_completos AS
SELECT 
    l.id_livro,
    l.titulo,
    l.isbn,
    l.ano_publicacao,
    l.quantidade_total,
    l.quantidade_disponivel,
    a.nome AS autor_nome,
    a.nacionalidade AS autor_nacionalidade,
    c.nome AS categoria_nome
FROM livro l
INNER JOIN autor a ON l.id_autor = a.id_autor
INNER JOIN categoria c ON l.id_categoria = c.id_categoria;

-- View: Empréstimos ativos
CREATE OR REPLACE VIEW vw_emprestimos_ativos AS
SELECT 
    e.id_emprestimo,
    u.nome AS usuario_nome,
    u.cpf AS usuario_cpf,
    l.titulo AS livro_titulo,
    e.data_emprestimo,
    e.data_devolucao_prevista,
    e.status,
    DATEDIFF(CURDATE(), e.data_devolucao_prevista) AS dias_atraso
FROM emprestimo e
INNER JOIN usuario u ON e.id_usuario = u.id_usuario
INNER JOIN livro l ON e.id_livro = l.id_livro
WHERE e.status IN ('ATIVO', 'ATRASADO');
