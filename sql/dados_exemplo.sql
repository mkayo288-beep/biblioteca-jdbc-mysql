-- ============================================
-- Dados de Exemplo para Testes
-- ============================================

USE biblioteca_db;

-- Inserir Categorias
INSERT INTO categoria (nome, descricao) VALUES
('Ficção', 'Livros de ficção literária'),
('Romance', 'Livros de romance'),
('Tecnologia', 'Livros sobre tecnologia e programação'),
('História', 'Livros de história e biografias'),
('Ciência', 'Livros científicos e acadêmicos');

-- Inserir Autores
INSERT INTO autor (nome, nacionalidade, data_nascimento) VALUES
('Machado de Assis', 'Brasileiro', '1839-06-21'),
('Clarice Lispector', 'Brasileira', '1920-12-10'),
('Robert C. Martin', 'Americano', '1952-12-05'),
('Martin Fowler', 'Britânico', '1963-12-18'),
('Yuval Noah Harari', 'Israelense', '1976-02-24');

-- Inserir Livros
INSERT INTO livro (titulo, isbn, ano_publicacao, quantidade_total, quantidade_disponivel, id_categoria, id_autor) VALUES
('Dom Casmurro', '978-8535908770', 1899, 3, 3, 1, 1),
('Memórias Póstumas de Brás Cubas', '978-8535911664', 1881, 2, 2, 1, 1),
('A Hora da Estrela', '978-8520925683', 1977, 2, 1, 2, 2),
('Clean Code', '978-0132350884', 2008, 5, 4, 3, 3),
('Refactoring', '978-0134757599', 2018, 3, 3, 3, 4),
('Sapiens', '978-0062316097', 2011, 4, 3, 4, 5);

-- Inserir Usuários
INSERT INTO usuario (nome, cpf, email, telefone, data_cadastro) VALUES
('João Silva', '123.456.789-00', 'joao.silva@email.com', '(11) 98765-4321', '2024-01-15'),
('Maria Santos', '987.654.321-00', 'maria.santos@email.com', '(11) 91234-5678', '2024-02-20'),
('Pedro Oliveira', '456.789.123-00', 'pedro.oliveira@email.com', '(11) 99876-5432', '2024-03-10'),
('Ana Costa', '321.654.987-00', 'ana.costa@email.com', '(11) 97654-3210', '2024-04-05');

-- Inserir Empréstimos
INSERT INTO emprestimo (id_livro, id_usuario, data_emprestimo, data_devolucao_prevista, data_devolucao_real, status) VALUES
(3, 1, '2024-11-01', '2024-11-15', NULL, 'ATIVO'),
(4, 2, '2024-10-20', '2024-11-03', '2024-11-02', 'DEVOLVIDO'),
(6, 3, '2024-11-05', '2024-11-19', NULL, 'ATIVO');
