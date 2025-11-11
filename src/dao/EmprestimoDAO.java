package dao;

import config.DatabaseConnection;
import model.Emprestimo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe DAO para operações CRUD da entidade Emprestimo.
 */
public class EmprestimoDAO {
    
    /**
     * Insere um novo empréstimo no banco de dados.
     * 
     * @param emprestimo objeto Emprestimo a ser inserido
     * @return true se a inserção foi bem-sucedida, false caso contrário
     */
    public boolean inserir(Emprestimo emprestimo) {
        String sql = "INSERT INTO emprestimo (id_livro, id_usuario, data_emprestimo, " +
                     "data_devolucao_prevista, data_devolucao_real, status) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, emprestimo.getIdLivro());
            stmt.setInt(2, emprestimo.getIdUsuario());
            stmt.setDate(3, emprestimo.getDataEmprestimo() != null ? 
                         Date.valueOf(emprestimo.getDataEmprestimo()) : null);
            stmt.setDate(4, emprestimo.getDataDevolucaoPrevista() != null ? 
                         Date.valueOf(emprestimo.getDataDevolucaoPrevista()) : null);
            stmt.setDate(5, emprestimo.getDataDevolucaoReal() != null ? 
                         Date.valueOf(emprestimo.getDataDevolucaoReal()) : null);
            stmt.setString(6, emprestimo.getStatus());
            
            int rowsAffected = stmt.executeUpdate();
            
            if (rowsAffected > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    emprestimo.setIdEmprestimo(rs.getInt(1));
                }
                return true;
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao inserir empréstimo: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Busca um empréstimo por ID.
     * 
     * @param id ID do empréstimo
     * @return objeto Emprestimo ou null se não encontrado
     */
    public Emprestimo buscarPorId(int id) {
        String sql = "SELECT * FROM emprestimo WHERE id_emprestimo = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return new Emprestimo(
                    rs.getInt("id_emprestimo"),
                    rs.getInt("id_livro"),
                    rs.getInt("id_usuario"),
                    rs.getDate("data_emprestimo") != null ? 
                        rs.getDate("data_emprestimo").toLocalDate() : null,
                    rs.getDate("data_devolucao_prevista") != null ? 
                        rs.getDate("data_devolucao_prevista").toLocalDate() : null,
                    rs.getDate("data_devolucao_real") != null ? 
                        rs.getDate("data_devolucao_real").toLocalDate() : null,
                    rs.getString("status")
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao buscar empréstimo: " + e.getMessage());
        }
        
        return null;
    }
    
    /**
     * Lista todos os empréstimos.
     * 
     * @return lista de empréstimos
     */
    public List<Emprestimo> listarTodos() {
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = "SELECT * FROM emprestimo ORDER BY data_emprestimo DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Emprestimo emprestimo = new Emprestimo(
                    rs.getInt("id_emprestimo"),
                    rs.getInt("id_livro"),
                    rs.getInt("id_usuario"),
                    rs.getDate("data_emprestimo") != null ? 
                        rs.getDate("data_emprestimo").toLocalDate() : null,
                    rs.getDate("data_devolucao_prevista") != null ? 
                        rs.getDate("data_devolucao_prevista").toLocalDate() : null,
                    rs.getDate("data_devolucao_real") != null ? 
                        rs.getDate("data_devolucao_real").toLocalDate() : null,
                    rs.getString("status")
                );
                emprestimos.add(emprestimo);
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao listar empréstimos: " + e.getMessage());
        }
        
        return emprestimos;
    }
    
    /**
     * Atualiza um empréstimo existente.
     * 
     * @param emprestimo objeto Emprestimo com dados atualizados
     * @return true se a atualização foi bem-sucedida, false caso contrário
     */
    public boolean atualizar(Emprestimo emprestimo) {
        String sql = "UPDATE emprestimo SET id_livro = ?, id_usuario = ?, data_emprestimo = ?, " +
                     "data_devolucao_prevista = ?, data_devolucao_real = ?, status = ? " +
                     "WHERE id_emprestimo = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, emprestimo.getIdLivro());
            stmt.setInt(2, emprestimo.getIdUsuario());
            stmt.setDate(3, emprestimo.getDataEmprestimo() != null ? 
                         Date.valueOf(emprestimo.getDataEmprestimo()) : null);
            stmt.setDate(4, emprestimo.getDataDevolucaoPrevista() != null ? 
                         Date.valueOf(emprestimo.getDataDevolucaoPrevista()) : null);
            stmt.setDate(5, emprestimo.getDataDevolucaoReal() != null ? 
                         Date.valueOf(emprestimo.getDataDevolucaoReal()) : null);
            stmt.setString(6, emprestimo.getStatus());
            stmt.setInt(7, emprestimo.getIdEmprestimo());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar empréstimo: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Exclui um empréstimo do banco de dados.
     * 
     * @param id ID do empréstimo a ser excluído
     * @return true se a exclusão foi bem-sucedida, false caso contrário
     */
    public boolean excluir(int id) {
        String sql = "DELETE FROM emprestimo WHERE id_emprestimo = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
            
        } catch (SQLException e) {
            System.err.println("Erro ao excluir empréstimo: " + e.getMessage());
        }
        
        return false;
    }
    
    /**
     * Lista empréstimos ativos (não devolvidos).
     * 
     * @return lista de empréstimos ativos
     */
    public List<Emprestimo> listarAtivos() {
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = "SELECT * FROM emprestimo WHERE status IN ('ATIVO', 'ATRASADO') " +
                     "ORDER BY data_devolucao_prevista";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Emprestimo emprestimo = new Emprestimo(
                    rs.getInt("id_emprestimo"),
                    rs.getInt("id_livro"),
                    rs.getInt("id_usuario"),
                    rs.getDate("data_emprestimo") != null ? 
                        rs.getDate("data_emprestimo").toLocalDate() : null,
                    rs.getDate("data_devolucao_prevista") != null ? 
                        rs.getDate("data_devolucao_prevista").toLocalDate() : null,
                    rs.getDate("data_devolucao_real") != null ? 
                        rs.getDate("data_devolucao_real").toLocalDate() : null,
                    rs.getString("status")
                );
                emprestimos.add(emprestimo);
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao listar empréstimos ativos: " + e.getMessage());
        }
        
        return emprestimos;
    }
    
    /**
     * Lista empréstimos de um usuário específico.
     * 
     * @param idUsuario ID do usuário
     * @return lista de empréstimos do usuário
     */
    public List<Emprestimo> listarPorUsuario(int idUsuario) {
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = "SELECT * FROM emprestimo WHERE id_usuario = ? ORDER BY data_emprestimo DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idUsuario);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Emprestimo emprestimo = new Emprestimo(
                    rs.getInt("id_emprestimo"),
                    rs.getInt("id_livro"),
                    rs.getInt("id_usuario"),
                    rs.getDate("data_emprestimo") != null ? 
                        rs.getDate("data_emprestimo").toLocalDate() : null,
                    rs.getDate("data_devolucao_prevista") != null ? 
                        rs.getDate("data_devolucao_prevista").toLocalDate() : null,
                    rs.getDate("data_devolucao_real") != null ? 
                        rs.getDate("data_devolucao_real").toLocalDate() : null,
                    rs.getString("status")
                );
                emprestimos.add(emprestimo);
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao listar empréstimos por usuário: " + e.getMessage());
        }
        
        return emprestimos;
    }
}
