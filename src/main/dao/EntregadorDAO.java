package main.dao;

import main.entity.Entregador;
import main.conexao.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EntregadorDAO {
    
    public void inserir(Entregador entregador) throws SQLException {
        String sql = "INSERT INTO entregador (nome, email, telefone, veiculo, disponivel) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, entregador.getNome());
            stmt.setString(2, entregador.getEmail());
            stmt.setString(3, entregador.getTelefone());
            stmt.setString(4, entregador.getVeiculo());
            stmt.setBoolean(5, entregador.isDisponivel());
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                entregador.setId(rs.getInt(1));
            }
        }
    }
    
    public Entregador buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM entregador WHERE id_entregador = ?";
        
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Entregador e = new Entregador();
                e.setId(rs.getInt("id_entregador"));
                e.setNome(rs.getString("nome"));
                e.setEmail(rs.getString("email"));
                e.setTelefone(rs.getString("telefone"));
                e.setVeiculo(rs.getString("veiculo"));
                e.setDisponivel(rs.getBoolean("disponivel"));
                return e;
            }
        }
        return null;
    }
    
    public List<Entregador> listarTodos() throws SQLException {
        List<Entregador> entregadores = new ArrayList<>();
        String sql = "SELECT * FROM entregador ORDER BY nome";
        
        try (Connection conn = Conexao.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Entregador e = new Entregador();
                e.setId(rs.getInt("id_entregador"));
                e.setNome(rs.getString("nome"));
                e.setEmail(rs.getString("email"));
                e.setTelefone(rs.getString("telefone"));
                e.setVeiculo(rs.getString("veiculo"));
                e.setDisponivel(rs.getBoolean("disponivel"));
                entregadores.add(e);
            }
        }
        return entregadores;
    }
    
    public List<Entregador> listarDisponiveis() throws SQLException {
        List<Entregador> entregadores = new ArrayList<>();
        String sql = "SELECT * FROM entregador WHERE disponivel = TRUE ORDER BY nome";
        
        try (Connection conn = Conexao.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Entregador e = new Entregador();
                e.setId(rs.getInt("id_entregador"));
                e.setNome(rs.getString("nome"));
                e.setEmail(rs.getString("email"));
                e.setTelefone(rs.getString("telefone"));
                e.setVeiculo(rs.getString("veiculo"));
                e.setDisponivel(rs.getBoolean("disponivel"));
                entregadores.add(e);
            }
        }
        return entregadores;
    }
    
    public void atualizar(Entregador entregador) throws SQLException {
        String sql = "UPDATE entregador SET nome = ?, email = ?, telefone = ?, veiculo = ?, disponivel = ? WHERE id_entregador = ?";
        
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, entregador.getNome());
            stmt.setString(2, entregador.getEmail());
            stmt.setString(3, entregador.getTelefone());
            stmt.setString(4, entregador.getVeiculo());
            stmt.setBoolean(5, entregador.isDisponivel());
            stmt.setInt(6, entregador.getId());
            stmt.executeUpdate();
        }
    }
    
    public void atualizarDisponibilidade(int id, boolean disponivel) throws SQLException {
        String sql = "UPDATE entregador SET disponivel = ? WHERE id_entregador = ?";
        
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBoolean(1, disponivel);
            stmt.setInt(2, id);
            stmt.executeUpdate();
        }
    }
    
    public void deletar(int id) throws SQLException {
        String sql = "DELETE FROM entregador WHERE id_entregador = ?";
        
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}