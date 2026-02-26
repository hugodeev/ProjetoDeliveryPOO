package main.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int id;
    private int idCliente;
    private Integer idEntregador;
    private String status;
    private List<ItemPedido> itens = new ArrayList<>();
    
    public static class ItemPedido {
        private int idProduto;
        private String nomeProduto;
        private BigDecimal preco;
        private int quantidade;
        
        public ItemPedido(int idProduto, String nomeProduto, BigDecimal preco, int quantidade) {
            this.idProduto = idProduto;
            this.nomeProduto = nomeProduto;
            this.preco = preco;
            this.quantidade = quantidade;
        }
        
        public int getIdProduto() { return idProduto; }
        public String getNomeProduto() { return nomeProduto; }
        public BigDecimal getPreco() { return preco; }
        public int getQuantidade() { return quantidade; }
        
        public BigDecimal getSubtotal() {
            return preco.multiply(new BigDecimal(quantidade));
        }
    }
    
    public Pedido() {
        this.status = "Solicitado";
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }
    public Integer getIdEntregador() { return idEntregador; }
    public void setIdEntregador(Integer idEntregador) { this.idEntregador = idEntregador; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public List<ItemPedido> getItens() { return itens; }
    
    public void adicionarItem(int idProduto, String nome, BigDecimal preco, int quantidade) {
        itens.add(new ItemPedido(idProduto, nome, preco, quantidade));
    }
    
    public BigDecimal calcularTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (ItemPedido item : itens) {
            total = total.add(item.getSubtotal());
        }
        return total;
    }
    
    public void exibir() {
        System.out.println("\n=== PEDIDO #" + id + " ===");
        System.out.println("Cliente: " + idCliente);
        System.out.println("Status: " + status);
        System.out.println("Entregador: " + (idEntregador != null ? idEntregador : "Não atribuído"));
        System.out.println("Itens:");
        for (ItemPedido item : itens) {
            System.out.printf("  %d x %s = R$ %.2f%n", 
                item.getQuantidade(), item.getNomeProduto(), item.getSubtotal());
        }
        System.out.printf("TOTAL: R$ %.2f%n", calcularTotal());
    }
}