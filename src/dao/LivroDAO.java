package dao;

import config.DatabaseConnection;
import model.Livro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe DAO para operações CRUD da entidade Livro.
 */
public class LivroDAO {
    
    /**
     * Insere um novo livro no banco de dados.
     * 
     * @param livro objeto Livro a ser inserido
     * @return true se a inserção foi bem-sucedida, false caso contrário
     */
    public boolean inserir(Livro livro) {
        String sql = "INSERT INTO livro (titulo, isbn, ano_publicacao, quantidade_total, " +
                     "quantidade_disponivel, id_categoria, id_autor) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getIsbn());
            stmt.setInt(3, livro.getAnoPublicacao());
            stmt.setInt(4, livro.getQuantidadeTotal());
            stmt.setInt(5, livro.getQuantidadeDisponivel());
            stmt.setInt(6, livro.getIdCategoria());
            stmt.setInt(7, livro.getIdAutor());
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    livro.setIdLivro(rs.getInt(1));
                }
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao inserir livro: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Busca um livro por ID.
     * 
     * @param id ID do livro
     * @return objeto Livro ou null se não encontrado
     */
    public Livro buscarPorId(int id) {
        String sql = "SELECT * FROM livro WHERE id_livro = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Livro(
                    rs.getInt("id_livro"),
                    rs.getString("titulo"),
                    rs.getString("isbn"),
                    rs.getInt("ano_publicacao"),
                    rs.getInt("quantidade_total"),
                    rs.getInt("quantidade_disponivel"),
                    rs.getInt("id_categoria"),
                    rs.getInt("id_autor")
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao buscar livro: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Lista todos os livros.
     * 
     * @return lista de livros
     */
    public List<Livro> listarTodos() {
        List<Livro> livros = new ArrayList<>();
        String sql = "SELECT * FROM livro ORDER BY titulo";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Livro livro = new Livro(
                    rs.getInt("id_livro"),
                    rs.getString("titulo"),
                    rs.getString("isbn"),
                    rs.getInt("ano_publicacao"),
                    rs.getInt("quantidade_total"),
                    rs.getInt("quantidade_disponivel"),
                    rs.getInt("id_categoria"),
                    rs.getInt("id_autor")
                );
                livros.add(livro);
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao listar livros: " + e.getMessage());
        }
        
        return livros;
    }
    
    /**
     * Atualiza um livro existente.
     * 
     * @param livro objeto Livro com dados atualizados
     * @return true se a atualização foi bem-sucedida, false caso contrário
     */
    public boolean atualizar(Livro livro) {
        String sql = "UPDATE livro SET titulo = ?, isbn = ?, ano_publicacao = ?, " +
                     "quantidade_total = ?, quantidade_disponivel = ?, id_categoria = ?, " +
                     "id_autor = ? WHERE id_livro = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getIsbn());
            stmt.setInt(3, livro.getAnoPublicacao());
            stmt.setInt(4, livro.getQuantidadeTotal());
            stmt.setInt(5, livro.getQuantidadeDisponivel());
            stmt.setInt(6, livro.getIdCategoria());
            stmt.setInt(7, livro.getIdAutor());
            stmt.setInt(8, livro.getIdLivro());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar livro: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Exclui um livro do banco de dados.
     * 
     * @param id ID do livro a ser excluído
     * @return true se a exclusão foi bem-sucedida, false caso contrário
     */
    public boolean excluir(int id) {
        String sql = "DELETE FROM livro WHERE id_livro = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao excluir livro: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Busca livros por categoria.
     * 
     * @param idCategoria ID da categoria
     * @return lista de livros da categoria
     */
    public List<Livro> buscarPorCategoria(int idCategoria) {
        List<Livro> livros = new ArrayList<>();
        String sql = "SELECT * FROM livro WHERE id_categoria = ? ORDER BY titulo";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idCategoria);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Livro livro = new Livro(
                    rs.getInt("id_livro"),
                    rs.getString("titulo"),
                    rs.getString("isbn"),
                    rs.getInt("ano_publicacao"),
                    rs.getInt("quantidade_total"),
                    rs.getInt("quantidade_disponivel"),
                    rs.getInt("id_categoria"),
                    rs.getInt("id_autor")
                );
                livros.add(livro);
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao buscar livros por categoria: " + e.getMessage());
        }
        
        return livros;
    }
}
