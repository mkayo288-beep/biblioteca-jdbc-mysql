package main;

import config.DatabaseConnection;
import dao.*;
import model.*;

import java.time.LocalDate;
import java.util.List;

/**
 * Classe principal para demonstração do sistema de biblioteca.
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("=== Sistema de Biblioteca com JDBC ===\n");
        
        // Testa conexão com o banco
        if (DatabaseConnection.testConnection()) {
            System.out.println("✓ Conexão com banco de dados estabelecida com sucesso!\n");
        } else {
            System.err.println("✗ Erro ao conectar com o banco de dados!");
            return;
        }
        
        // Demonstração dos CRUDs
        demonstrarCategoria();
        demonstrarAutor();
        demonstrarLivro();
        demonstrarUsuario();
        demonstrarEmprestimo();
        
        System.out.println("\n=== Fim da demonstração ===");
    }
    
    /**
     * Demonstra operações CRUD de Categoria.
     */
    private static void demonstrarCategoria() {
        System.out.println("--- CRUD de Categoria ---");
        CategoriaDAO categoriaDAO = new CategoriaDAO();
        
        // CREATE
        Categoria novaCategoria = new Categoria("Suspense", "Livros de suspense e mistério");
        if (categoriaDAO.inserir(novaCategoria)) {
            System.out.println("✓ Categoria inserida: " + novaCategoria);
        }
        
        // READ
        List<Categoria> categorias = categoriaDAO.listarTodos();
        System.out.println("✓ Total de categorias: " + categorias.size());
        
        // UPDATE
        if (!categorias.isEmpty()) {
            Categoria categoria = categorias.get(0);
            categoria.setDescricao("Descrição atualizada");
            if (categoriaDAO.atualizar(categoria)) {
                System.out.println("✓ Categoria atualizada");
            }
        }
        
        System.out.println();
    }
    
    /**
     * Demonstra operações CRUD de Autor.
     */
    private static void demonstrarAutor() {
        System.out.println("--- CRUD de Autor ---");
        AutorDAO autorDAO = new AutorDAO();
        
        // CREATE
        Autor novoAutor = new Autor("Agatha Christie", "Britânica", LocalDate.of(1890, 9, 15));
        if (autorDAO.inserir(novoAutor)) {
            System.out.println("✓ Autor inserido: " + novoAutor);
        }
        
        // READ
        List<Autor> autores = autorDAO.listarTodos();
        System.out.println("✓ Total de autores: " + autores.size());
        
        // Buscar por ID
        if (!autores.isEmpty()) {
            Autor autor = autorDAO.buscarPorId(autores.get(0).getIdAutor());
            if (autor != null) {
                System.out.println("✓ Autor encontrado: " + autor.getNome());
            }
        }
        
        System.out.println();
    }
    
    /**
     * Demonstra operações CRUD de Livro.
     */
    private static void demonstrarLivro() {
        System.out.println("--- CRUD de Livro ---");
        LivroDAO livroDAO = new LivroDAO();
        
        // READ
        List<Livro> livros = livroDAO.listarTodos();
        System.out.println("✓ Total de livros: " + livros.size());
        
        // Listar livros
        for (Livro livro : livros) {
            System.out.println("  - " + livro.getTitulo() + " (Disponíveis: " + 
                             livro.getQuantidadeDisponivel() + "/" + livro.getQuantidadeTotal() + ")");
        }
        
        // Buscar por categoria
        if (!livros.isEmpty()) {
            int idCategoria = livros.get(0).getIdCategoria();
            List<Livro> livrosCategoria = livroDAO.buscarPorCategoria(idCategoria);
            System.out.println("✓ Livros na categoria " + idCategoria + ": " + livrosCategoria.size());
        }
        
        System.out.println();
    }
    
    /**
     * Demonstra operações CRUD de Usuario.
     */
    private static void demonstrarUsuario() {
        System.out.println("--- CRUD de Usuario ---");
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        
        // CREATE
        Usuario novoUsuario = new Usuario(
            "Carlos Mendes",
            "111.222.333-44",
            "carlos.mendes@email.com",
            "(11) 99999-8888",
            LocalDate.now()
        );
        if (usuarioDAO.inserir(novoUsuario)) {
            System.out.println("✓ Usuário inserido: " + novoUsuario.getNome());
        }
        
        // READ
        List<Usuario> usuarios = usuarioDAO.listarTodos();
        System.out.println("✓ Total de usuários: " + usuarios.size());
        
        // Buscar por CPF
        Usuario usuarioCpf = usuarioDAO.buscarPorCpf("123.456.789-00");
        if (usuarioCpf != null) {
            System.out.println("✓ Usuário encontrado por CPF: " + usuarioCpf.getNome());
        }
        
        System.out.println();
    }
    
    /**
     * Demonstra operações CRUD de Emprestimo.
     */
    private static void demonstrarEmprestimo() {
        System.out.println("--- CRUD de Emprestimo ---");
        EmprestimoDAO emprestimoDAO = new EmprestimoDAO();
        
        // READ
        List<Emprestimo> emprestimos = emprestimoDAO.listarTodos();
        System.out.println("✓ Total de empréstimos: " + emprestimos.size());
        
        // Listar empréstimos ativos
        List<Emprestimo> emprestimosAtivos = emprestimoDAO.listarAtivos();
        System.out.println("✓ Empréstimos ativos: " + emprestimosAtivos.size());
        
        // Listar empréstimos por usuário
        if (!emprestimos.isEmpty()) {
            int idUsuario = emprestimos.get(0).getIdUsuario();
            List<Emprestimo> emprestimosUsuario = emprestimoDAO.listarPorUsuario(idUsuario);
            System.out.println("✓ Empréstimos do usuário " + idUsuario + ": " + emprestimosUsuario.size());
        }
        
        // UPDATE - Devolver livro
        if (!emprestimosAtivos.isEmpty()) {
            Emprestimo emprestimo = emprestimosAtivos.get(0);
            emprestimo.setDataDevolucaoReal(LocalDate.now());
            emprestimo.setStatus("DEVOLVIDO");
            if (emprestimoDAO.atualizar(emprestimo)) {
                System.out.println("✓ Empréstimo atualizado para DEVOLVIDO");
            }
        }
        
        System.out.println();
    }
}
