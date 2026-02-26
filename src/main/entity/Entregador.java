package main.entity;

public class Entregador {
    private int id;
    private String nome;
    private String email;
    private String telefone;
    private String veiculo;
    private boolean disponivel;
    
    public Entregador() {
        this.disponivel = true;
    }
    
    public Entregador(String nome, String email, String telefone, String veiculo) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.veiculo = veiculo;
        this.disponivel = true;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public String getVeiculo() { return veiculo; }
    public void setVeiculo(String veiculo) { this.veiculo = veiculo; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }
    
    public void exibir() {
        System.out.printf("%d - %s | %s | %s | %s%n", 
            id, nome, email, veiculo, disponivel ? "Disponível" : "Ocupado");
    }
}