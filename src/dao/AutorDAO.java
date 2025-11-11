package dao;

import config.DatabaseConnection;
import model.Autor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe DAO para operações CRUD da entidade Autor.
 */
public class AutorDAO {
    
    /**
     * Insere um novo autor no banco de dados.
     * 
     * @param autor objeto Autor a ser inserido
     * @return true se a inserção foi bem-sucedida, false caso contrário
     */
    public boolean inserir(Autor autor) {
        String sql = "INSERT INTO autor (nome, nacionalidade, data_nascimento) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, autor.getNome());
            stmt.setString(2, autor.getNacionalidade());
            stmt.setDate(3, autor.getDataNascimento() != null ? 
                         Date.valueOf(autor.getDataNascimento()) : null);
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    autor.setIdAutor(rs.getInt(1));
                }
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao inserir autor: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Busca um autor por ID.
     * 
     * @param id ID do autor
     * @return objeto Autor ou null se não encontrado
     */
    public Autor buscarPorId(int id) {
        String sql = "SELECT * FROM autor WHERE id_autor = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Autor(
                    rs.getInt("id_autor"),
                    rs.getString("nome"),
                    rs.getString("nacionalidade"),
                    rs.getDate("data_nascimento") != null ? 
                        rs.getDate("data_nascimento").toLocalDate() : null
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao buscar autor: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Lista todos os autores.
     * 
     * @return lista de autores
     */
    public List<Autor> listarTodos() {
        List<Autor> autores = new ArrayList<>();
        String sql = "SELECT * FROM autor ORDER BY nome";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Autor autor = new Autor(
                    rs.getInt("id_autor"),
                    rs.getString("nome"),
                    rs.getString("nacionalidade"),
                    rs.getDate("data_nascimento") != null ? 
                        rs.getDate("data_nascimento").toLocalDate() : null
                );
                autores.add(autor);
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao listar autores: " + e.getMessage());
        }
        
        return autores;
    }
    
    /**
     * Atualiza um autor existente.
     * 
     * @param autor objeto Autor com dados atualizados
     * @return true se a atualização foi bem-sucedida, false caso contrário
     */
    public boolean atualizar(Autor autor) {
        String sql = "UPDATE autor SET nome = ?, nacionalidade = ?, data_nascimento = ? WHERE id_autor = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, autor.getNome());
            stmt.setString(2, autor.getNacionalidade());
            stmt.setDate(3, autor.getDataNascimento() != null ? 
                         Date.valueOf(autor.getDataNascimento()) : null);
            stmt.setInt(4, autor.getIdAutor());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar autor: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Exclui um autor do banco de dados.
     * 
     * @param id ID do autor a ser excluído
     * @return true se a exclusão foi bem-sucedida, false caso contrário
     */
    public boolean excluir(int id) {
        String sql = "DELETE FROM autor WHERE id_autor = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao excluir autor: " + e.getMessage());
        }
        
        return false;
    }
}
