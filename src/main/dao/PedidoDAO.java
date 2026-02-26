package main.dao;

import main.entity.Pedido;
import main.conexao.Conexao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {
    
    public int inserir(Pedido pedido) throws SQLException {
        Connection conn = null;
        try {
            conn = Conexao.getConnection();
            conn.setAutoCommit(false);
            
            String sql = "INSERT INTO pedido (id_cliente, id_entregador, status) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            stmt.setInt(1, pedido.getIdCliente());
            if (pedido.getIdEntregador() != null) {
                stmt.setInt(2, pedido.getIdEntregador());
            } else {
                stmt.setNull(2, Types.INTEGER);
            }
            stmt.setString(3, pedido.getStatus());
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                int idPedido = rs.getInt(1);
                pedido.setId(idPedido);
                
                String sqlItem = "INSERT INTO pedido_item (id_pedido, id_produto, quantidade) VALUES (?, ?, ?)";
                PreparedStatement stmtItem = conn.prepareStatement(sqlItem);
                
                for (Pedido.ItemPedido item : pedido.getItens()) {
                    stmtItem.setInt(1, idPedido);
                    stmtItem.setInt(2, item.getIdProduto());
                    stmtItem.setInt(3, item.getQuantidade());
                    stmtItem.executeUpdate();
                }
                
                conn.commit();
                return idPedido;
            }
            return -1;
            
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }
    
    public Pedido buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM pedido WHERE id_pedido = ?";
        
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Pedido p = new Pedido();
                p.setId(rs.getInt("id_pedido"));
                p.setIdCliente(rs.getInt("id_cliente"));
                p.setIdEntregador(rs.getInt("id_entregador"));
                if (rs.wasNull()) p.setIdEntregador(null);
                p.setStatus(rs.getString("status"));
                
                String sqlItens = "SELECT pi.*, pr.nome, pr.preco FROM pedido_item pi " +
                                  "JOIN produto pr ON pi.id_produto = pr.id_produto " +
                                  "WHERE pi.id_pedido = ?";
                PreparedStatement stmtItens = conn.prepareStatement(sqlItens);
                stmtItens.setInt(1, id);
                ResultSet rsItens = stmtItens.executeQuery();
                
                while (rsItens.next()) {
                    p.adicionarItem(
                        rsItens.getInt("id_produto"),
                        rsItens.getString("nome"),
                        rsItens.getBigDecimal("preco"),
                        rsItens.getInt("quantidade")
                    );
                }
                
                return p;
            }
        }
        return null;
    }
    
    public List<Pedido> listarTodos() throws SQLException {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT * FROM pedido ORDER BY id_pedido";
        
        try (Connection conn = Conexao.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Pedido p = new Pedido();
                p.setId(rs.getInt("id_pedido"));
                p.setIdCliente(rs.getInt("id_cliente"));
                p.setIdEntregador(rs.getInt("id_entregador"));
                if (rs.wasNull()) p.setIdEntregador(null);
                p.setStatus(rs.getString("status"));
                pedidos.add(p);
            }
        }
        return pedidos;
    }
    
    public List<Pedido> listarPorCliente(int idCliente) throws SQLException {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT * FROM pedido WHERE id_cliente = ? ORDER BY id_pedido";
        
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idCliente);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Pedido p = new Pedido();
                p.setId(rs.getInt("id_pedido"));
                p.setIdCliente(rs.getInt("id_cliente"));
                p.setIdEntregador(rs.getInt("id_entregador"));
                if (rs.wasNull()) p.setIdEntregador(null);
                p.setStatus(rs.getString("status"));
                pedidos.add(p);
            }
        }
        return pedidos;
    }
    
    public void atualizarStatus(int idPedido, String status) throws SQLException {
        String sql = "UPDATE pedido SET status = ? WHERE id_pedido = ?";
        
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, status);
            stmt.setInt(2, idPedido);
            stmt.executeUpdate();
        }
    }
    
    public void atribuirEntregador(int idPedido, int idEntregador) throws SQLException {
        String sql = "UPDATE pedido SET id_entregador = ? WHERE id_pedido = ?";
        
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, idEntregador);
            stmt.setInt(2, idPedido);
            stmt.executeUpdate();
        }
    }
    
    public void deletar(int idPedido) throws SQLException {
        Connection conn = null;
        try {
            conn = Conexao.getConnection();
            conn.setAutoCommit(false);
            
            String sqlItens = "DELETE FROM pedido_item WHERE id_pedido = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sqlItens)) {
                stmt.setInt(1, idPedido);
                stmt.executeUpdate();
            }
            
            String sqlPedido = "DELETE FROM pedido WHERE id_pedido = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sqlPedido)) {
                stmt.setInt(1, idPedido);
                stmt.executeUpdate();
            }
            
            conn.commit();
        } catch (SQLException e) {
            if (conn != null) conn.rollback();
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }
}