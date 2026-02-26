package main;

import main.dao.*;
import main.entity.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static ClienteDAO clienteDAO = new ClienteDAO();
    private static EntregadorDAO entregadorDAO = new EntregadorDAO();
    private static ProdutoDAO produtoDAO = new ProdutoDAO();
    private static PedidoDAO pedidoDAO = new PedidoDAO();
    
    public static void main(String[] args) {
        int opcao;
        
        do {
            System.out.println("\n=== SISTEMA DE DELIVERY ===");
            System.out.println("1. Clientes");
            System.out.println("2. Entregadores");
            System.out.println("3. Produtos");
            System.out.println("4. Pedidos");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine();
            
            try {
                switch (opcao) {
                    case 1: menuClientes(); break;
                    case 2: menuEntregadores(); break;
                    case 3: menuProdutos(); break;
                    case 4: menuPedidos(); break;
                    case 0: System.out.println("Saindo..."); break;
                    default: System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
                e.printStackTrace();
            }
        } while (opcao != 0);
        
        scanner.close();
    }
    
    // ========== CLIENTES ==========
    private static void menuClientes() throws Exception {
        int op;
        do {
            System.out.println("\n--- CLIENTES ---");
            System.out.println("1. Listar");
            System.out.println("2. Buscar por ID");
            System.out.println("3. Inserir");
            System.out.println("4. Atualizar");
            System.out.println("5. Deletar");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            
            op = scanner.nextInt();
            scanner.nextLine();
            
            switch (op) {
                case 1:
                    List<Cliente> clientes = clienteDAO.listarTodos();
                    if (clientes.isEmpty()) System.out.println("Nenhum cliente cadastrado!");
                    else for (Cliente c : clientes) c.exibir();
                    break;
                    
                case 2:
                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    Cliente c = clienteDAO.buscarPorId(id);
                    if (c != null) c.exibir();
                    else System.out.println("Cliente não encontrado!");
                    break;
                    
                case 3:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine();
                    
                    Cliente novo = new Cliente(nome, email, telefone);
                    clienteDAO.inserir(novo);
                    System.out.println("Cliente inserido! ID: " + novo.getId());
                    break;
                    
                case 4:
                    System.out.print("ID do cliente: ");
                    int idAtualizar = scanner.nextInt();
                    scanner.nextLine();
                    
                    Cliente cliente = clienteDAO.buscarPorId(idAtualizar);
                    if (cliente == null) {
                        System.out.println("Cliente não encontrado!");
                        break;
                    }
                    
                    System.out.println("Dados atuais:");
                    cliente.exibir();
                    System.out.println("Deixe em branco para manter:");
                    
                    System.out.print("Novo nome (" + cliente.getNome() + "): ");
                    String novoNome = scanner.nextLine();
                    if (!novoNome.isEmpty()) cliente.setNome(novoNome);
                    
                    System.out.print("Novo email (" + cliente.getEmail() + "): ");
                    String novoEmail = scanner.nextLine();
                    if (!novoEmail.isEmpty()) cliente.setEmail(novoEmail);
                    
                    System.out.print("Novo telefone (" + cliente.getTelefone() + "): ");
                    String novoTelefone = scanner.nextLine();
                    if (!novoTelefone.isEmpty()) cliente.setTelefone(novoTelefone);
                    
                    clienteDAO.atualizar(cliente);
                    System.out.println("Cliente atualizado!");
                    break;
                    
                case 5:
                    System.out.print("ID do cliente: ");
                    int idDeletar = scanner.nextInt();
                    scanner.nextLine();
                    
                    Cliente del = clienteDAO.buscarPorId(idDeletar);
                    if (del == null) {
                        System.out.println("Cliente não encontrado!");
                        break;
                    }
                    
                    del.exibir();
                    System.out.print("Confirma deleção? (S/N): ");
                    String confirma = scanner.nextLine();
                    
                    if (confirma.equalsIgnoreCase("S")) {
                        clienteDAO.deletar(idDeletar);
                        System.out.println("Cliente deletado!");
                    }
                    break;
            }
        } while (op != 0);
    }
    
    // ========== ENTREGADORES ==========
    private static void menuEntregadores() throws Exception {
        int op;
        do {
            System.out.println("\n--- ENTREGADORES ---");
            System.out.println("1. Listar todos");
            System.out.println("2. Listar disponíveis");
            System.out.println("3. Buscar por ID");
            System.out.println("4. Inserir");
            System.out.println("5. Atualizar");
            System.out.println("6. Alterar disponibilidade");
            System.out.println("7. Deletar");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            
            op = scanner.nextInt();
            scanner.nextLine();
            
            switch (op) {
                case 1:
                    List<Entregador> todos = entregadorDAO.listarTodos();
                    if (todos.isEmpty()) System.out.println("Nenhum entregador cadastrado!");
                    else for (Entregador e : todos) e.exibir();
                    break;
                    
                case 2:
                    List<Entregador> disponiveis = entregadorDAO.listarDisponiveis();
                    if (disponiveis.isEmpty()) System.out.println("Nenhum entregador disponível!");
                    else for (Entregador e : disponiveis) e.exibir();
                    break;
                    
                case 3:
                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    Entregador ent = entregadorDAO.buscarPorId(id);
                    if (ent != null) ent.exibir();
                    else System.out.println("Entregador não encontrado!");
                    break;
                    
                case 4:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine();
                    System.out.print("Veículo: ");
                    String veiculo = scanner.nextLine();
                    
                    Entregador novo = new Entregador(nome, email, telefone, veiculo);
                    entregadorDAO.inserir(novo);
                    System.out.println("Entregador inserido! ID: " + novo.getId());
                    break;
                    
                case 5:
                    System.out.print("ID do entregador: ");
                    int idAtualizar = scanner.nextInt();
                    scanner.nextLine();
                    
                    Entregador entregador = entregadorDAO.buscarPorId(idAtualizar);
                    if (entregador == null) {
                        System.out.println("Entregador não encontrado!");
                        break;
                    }
                    
                    System.out.println("Dados atuais:");
                    entregador.exibir();
                    System.out.println("Deixe em branco para manter:");
                    
                    System.out.print("Novo nome (" + entregador.getNome() + "): ");
                    String novoNome = scanner.nextLine();
                    if (!novoNome.isEmpty()) entregador.setNome(novoNome);
                    
                    System.out.print("Novo email (" + entregador.getEmail() + "): ");
                    String novoEmail = scanner.nextLine();
                    if (!novoEmail.isEmpty()) entregador.setEmail(novoEmail);
                    
                    System.out.print("Novo telefone (" + entregador.getTelefone() + "): ");
                    String novoTelefone = scanner.nextLine();
                    if (!novoTelefone.isEmpty()) entregador.setTelefone(novoTelefone);
                    
                    System.out.print("Novo veículo (" + entregador.getVeiculo() + "): ");
                    String novoVeiculo = scanner.nextLine();
                    if (!novoVeiculo.isEmpty()) entregador.setVeiculo(novoVeiculo);
                    
                    entregadorDAO.atualizar(entregador);
                    System.out.println("Entregador atualizado!");
                    break;
                    
                case 6:
                    System.out.print("ID do entregador: ");
                    int idDisp = scanner.nextInt();
                    scanner.nextLine();
                    
                    Entregador e = entregadorDAO.buscarPorId(idDisp);
                    if (e == null) {
                        System.out.println("Entregador não encontrado!");
                        break;
                    }
                    
                    System.out.println("Disponibilidade atual: " + (e.isDisponivel() ? "Disponível" : "Ocupado"));
                    System.out.print("Nova disponibilidade (1-Disponível / 0-Ocupado): ");
                    int disp = scanner.nextInt();
                    scanner.nextLine();
                    
                    entregadorDAO.atualizarDisponibilidade(idDisp, disp == 1);
                    System.out.println("Disponibilidade alterada!");
                    break;
                    
                case 7:
                    System.out.print("ID do entregador: ");
                    int idDeletar = scanner.nextInt();
                    scanner.nextLine();
                    
                    Entregador del = entregadorDAO.buscarPorId(idDeletar);
                    if (del == null) {
                        System.out.println("Entregador não encontrado!");
                        break;
                    }
                    
                    del.exibir();
                    System.out.print("Confirma deleção? (S/N): ");
                    String confirma = scanner.nextLine();
                    
                    if (confirma.equalsIgnoreCase("S")) {
                        entregadorDAO.deletar(idDeletar);
                        System.out.println("Entregador deletado!");
                    }
                    break;
            }
        } while (op != 0);
    }
    
    // ========== PRODUTOS ==========
    private static void menuProdutos() throws Exception {
        int op;
        do {
            System.out.println("\n--- PRODUTOS ---");
            System.out.println("1. Listar");
            System.out.println("2. Buscar por ID");
            System.out.println("3. Inserir");
            System.out.println("4. Atualizar");
            System.out.println("5. Deletar");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            
            op = scanner.nextInt();
            scanner.nextLine();
            
            switch (op) {
                case 1:
                    List<Produto> produtos = produtoDAO.listarTodos();
                    if (produtos.isEmpty()) System.out.println("Nenhum produto cadastrado!");
                    else for (Produto p : produtos) p.exibir();
                    break;
                    
                case 2:
                    System.out.print("ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    Produto prod = produtoDAO.buscarPorId(id);
                    if (prod != null) prod.exibir();
                    else System.out.println("Produto não encontrado!");
                    break;
                    
                case 3:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Preço: ");
                    BigDecimal preco = scanner.nextBigDecimal();
                    scanner.nextLine();
                    
                    Produto novo = new Produto(nome, preco);
                    produtoDAO.inserir(novo);
                    System.out.println("Produto inserido! ID: " + novo.getId());
                    break;
                    
                case 4:
                    System.out.print("ID do produto: ");
                    int idAtualizar = scanner.nextInt();
                    scanner.nextLine();
                    
                    Produto produto = produtoDAO.buscarPorId(idAtualizar);
                    if (produto == null) {
                        System.out.println("Produto não encontrado!");
                        break;
                    }
                    
                    System.out.println("Dados atuais:");
                    produto.exibir();
                    System.out.println("Deixe em branco para manter:");
                    
                    System.out.print("Novo nome (" + produto.getNome() + "): ");
                    String novoNome = scanner.nextLine();
                    if (!novoNome.isEmpty()) produto.setNome(novoNome);
                    
                    System.out.print("Novo preço (" + produto.getPreco() + "): ");
                    String novoPreco = scanner.nextLine();
                    if (!novoPreco.isEmpty()) {
                        produto.setPreco(new BigDecimal(novoPreco));
                    }
                    
                    produtoDAO.atualizar(produto);
                    System.out.println("Produto atualizado!");
                    break;
                    
                case 5:
                    System.out.print("ID do produto: ");
                    int idDeletar = scanner.nextInt();
                    scanner.nextLine();
                    
                    Produto del = produtoDAO.buscarPorId(idDeletar);
                    if (del == null) {
                        System.out.println("Produto não encontrado!");
                        break;
                    }
                    
                    del.exibir();
                    System.out.print("Confirma deleção? (S/N): ");
                    String confirma = scanner.nextLine();
                    
                    if (confirma.equalsIgnoreCase("S")) {
                        produtoDAO.deletar(idDeletar);
                        System.out.println("Produto deletado!");
                    }
                    break;
            }
        } while (op != 0);
    }
    
    // ========== PEDIDOS ==========
    private static void menuPedidos() throws Exception {
        int op;
        do {
            System.out.println("\n--- PEDIDOS ---");
            System.out.println("1. Listar todos");
            System.out.println("2. Buscar por ID");
            System.out.println("3. Pedidos por cliente");
            System.out.println("4. Novo pedido");
            System.out.println("5. Atualizar status");
            System.out.println("6. Atribuir entregador");
            System.out.println("7. Cancelar pedido");
            System.out.println("8. Excluir pedido");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");
            
            op = scanner.nextInt();
            scanner.nextLine();
            
            switch (op) {
                case 1:
                    List<Pedido> pedidos = pedidoDAO.listarTodos();
                    if (pedidos.isEmpty()) {
                        System.out.println("Nenhum pedido!");
                    } else {
                        for (Pedido p : pedidos) {
                            System.out.println("Pedido " + p.getId() + 
                                             " - Cliente " + p.getIdCliente() + 
                                             " - " + p.getStatus());
                        }
                    }
                    break;
                    
                case 2:
                    System.out.print("ID do pedido: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    
                    Pedido ped = pedidoDAO.buscarPorId(id);
                    if (ped != null) ped.exibir();
                    else System.out.println("Pedido não encontrado!");
                    break;
                    
                case 3:
                    System.out.print("ID do cliente: ");
                    int idCli = scanner.nextInt();
                    scanner.nextLine();
                    
                    List<Pedido> clientePedidos = pedidoDAO.listarPorCliente(idCli);
                    if (clientePedidos.isEmpty()) {
                        System.out.println("Cliente não tem pedidos!");
                    } else {
                        for (Pedido p : clientePedidos) {
                            System.out.println("Pedido " + p.getId() + " - " + p.getStatus());
                        }
                    }
                    break;
                    
                case 4:
                    System.out.print("ID do cliente: ");
                    int idCliente = scanner.nextInt();
                    scanner.nextLine();
                    
                    if (clienteDAO.buscarPorId(idCliente) == null) {
                        System.out.println("Cliente não encontrado!");
                        break;
                    }
                    
                    Pedido novo = new Pedido();
                    novo.setIdCliente(idCliente);
                    
                    char continuar = 0;
                    do {
                        List<Produto> produtos = produtoDAO.listarTodos();
                        if (produtos.isEmpty()) {
                            System.out.println("Cadastre produtos primeiro!");
                            return;
                        }
                        
                        System.out.println("\nProdutos disponíveis:");
                        for (Produto p : produtos) p.exibir();
                        
                        System.out.print("ID do produto: ");
                        int idProd = scanner.nextInt();
                        scanner.nextLine();
                        
                        Produto produto = produtoDAO.buscarPorId(idProd);
                        if (produto == null) {
                            System.out.println("Produto não encontrado!");
                            continue;
                        }
                        
                        System.out.print("Quantidade: ");
                        int qtd = scanner.nextInt();
                        scanner.nextLine();
                        
                        novo.adicionarItem(produto.getId(), produto.getNome(), produto.getPreco(), qtd);
                        System.out.println("Produto adicionado!");
                        
                        System.out.print("Adicionar mais produtos? (S/N): ");
                        continuar = scanner.nextLine().charAt(0);
                    } while (continuar == 'S' || continuar == 's');
                    
                    if (novo.getItens().isEmpty()) {
                        System.out.println("Pedido cancelado!");
                        break;
                    }
                    
                    System.out.print("Atribuir entregador agora? (S/N): ");
                    String resp = scanner.nextLine();
                    if (resp.equalsIgnoreCase("S")) {
                        List<Entregador> disponiveis = entregadorDAO.listarDisponiveis();
                        if (!disponiveis.isEmpty()) {
                            System.out.println("\nEntregadores disponíveis:");
                            for (Entregador e : disponiveis) e.exibir();
                            
                            System.out.print("ID do entregador: ");
                            int idEnt = scanner.nextInt();
                            scanner.nextLine();
                            
                            Entregador ent = entregadorDAO.buscarPorId(idEnt);
                            if (ent != null && ent.isDisponivel()) {
                                novo.setIdEntregador(idEnt);
                                entregadorDAO.atualizarDisponibilidade(idEnt, false);
                            }
                        } else {
                            System.out.println("Nenhum entregador disponível!");
                        }
                    }
                    
                    int idPedido = pedidoDAO.inserir(novo);
                    System.out.println("Pedido criado! ID: " + idPedido);
                    novo.exibir();
                    break;
                    
                case 5:
                    System.out.print("ID do pedido: ");
                    int idPed = scanner.nextInt();
                    scanner.nextLine();
                    
                    Pedido p = pedidoDAO.buscarPorId(idPed);
                    if (p == null) {
                        System.out.println("Pedido não encontrado!");
                        break;
                    }
                    
                    System.out.println("Status atual: " + p.getStatus());
                    System.out.println("Novo status (Solicitado/Em preparo/Saiu para entrega/Entregue/Cancelado): ");
                    String novoStatus = scanner.nextLine();
                    
                    pedidoDAO.atualizarStatus(idPed, novoStatus);
                    
                    if (novoStatus.equalsIgnoreCase("Entregue") && p.getIdEntregador() != null) {
                        entregadorDAO.atualizarDisponibilidade(p.getIdEntregador(), true);
                    }
                    
                    System.out.println("Status atualizado!");
                    break;
                    
                case 6:
                    System.out.print("ID do pedido: ");
                    int idP = scanner.nextInt();
                    scanner.nextLine();
                    
                    Pedido pedido = pedidoDAO.buscarPorId(idP);
                    if (pedido == null) {
                        System.out.println("Pedido não encontrado!");
                        break;
                    }
                    
                    if (pedido.getIdEntregador() != null) {
                        System.out.println("Pedido já tem entregador: " + pedido.getIdEntregador());
                        System.out.print("Deseja alterar? (S/N): ");
                        String r = scanner.nextLine();
                        if (!r.equalsIgnoreCase("S")) break;
                        
                        entregadorDAO.atualizarDisponibilidade(pedido.getIdEntregador(), true);
                    }
                    
                    List<Entregador> disponiveis = entregadorDAO.listarDisponiveis();
                    if (disponiveis.isEmpty()) {
                        System.out.println("Nenhum entregador disponível!");
                        break;
                    }
                    
                    System.out.println("Entregadores disponíveis:");
                    for (Entregador e : disponiveis) e.exibir();
                    
                    System.out.print("ID do entregador: ");
                    int idE = scanner.nextInt();
                    scanner.nextLine();
                    
                    Entregador ent = entregadorDAO.buscarPorId(idE);
                    if (ent == null || !ent.isDisponivel()) {
                        System.out.println("Entregador inválido!");
                        break;
                    }
                    
                    pedidoDAO.atribuirEntregador(idP, idE);
                    entregadorDAO.atualizarDisponibilidade(idE, false);
                    System.out.println("Entregador atribuído!");
                    break;
                    
                case 7:
                    System.out.print("ID do pedido: ");
                    int idCanc = scanner.nextInt();
                    scanner.nextLine();
                    
                    Pedido canc = pedidoDAO.buscarPorId(idCanc);
                    if (canc == null) {
                        System.out.println("Pedido não encontrado!");
                        break;
                    }
                    
                    if (canc.getStatus().equals("Entregue")) {
                        System.out.println("Pedido já entregue não pode ser cancelado!");
                        break;
                    }
                    
                    pedidoDAO.atualizarStatus(idCanc, "Cancelado");
                    
                    if (canc.getIdEntregador() != null) {
                        entregadorDAO.atualizarDisponibilidade(canc.getIdEntregador(), true);
                    }
                    
                    System.out.println("Pedido cancelado!");
                    break;
                    
                case 8:
                    System.out.print("ID do pedido: ");
                    int idDel = scanner.nextInt();
                    scanner.nextLine();
                    
                    Pedido del = pedidoDAO.buscarPorId(idDel);
                    if (del == null) {
                        System.out.println("Pedido não encontrado!");
                        break;
                    }
                    
                    del.exibir();
                    System.out.print("Confirma exclusão? (S/N): ");
                    String confirma = scanner.nextLine();
                    
                    if (confirma.equalsIgnoreCase("S")) {
                        if (del.getIdEntregador() != null && !del.getStatus().equals("Entregue")) {
                            entregadorDAO.atualizarDisponibilidade(del.getIdEntregador(), true);
                        }
                        
                        pedidoDAO.deletar(idDel);
                        System.out.println("Pedido excluído!");
                    }
                    break;
            }
        } while (op != 0);
    }
}