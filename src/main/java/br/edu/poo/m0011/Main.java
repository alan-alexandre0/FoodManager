package br.edu.poo.m0011;

import br.edu.poo.m0011.dao.PedidoDAO;
import br.edu.poo.m0011.database.Conexao;
import br.edu.poo.m0011.model.Pedido;
import br.edu.poo.m0011.model.Produto;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;
import br.edu.poo.m0011.dao.ProdutoDAO;
import br.edu.poo.m0011.service.ViaCepService;
import br.edu.poo.m0011.model.Endereco;

public class Main {
    private static Produto produto;

    public static void main(String[] args) throws IllegalAccessException {

        Scanner scanner = new Scanner(System.in);
        int opcao = 0;
        while (opcao != 3) {

            System.out.println("===== FOODMANAGER =====");
            System.out.println("1 - Produtos");
            System.out.println("2 - Pedidos");
            System.out.println("3 - Sair");
            System.out.println("Escolha uma opção:");

            opcao = scanner.nextInt();

        switch (opcao) {

            case 1:{
                int opcaoProduto = 0;
                while (opcaoProduto != 5) {
                    System.out.println("===== MENU DE PRODUTOS =====");
                    System.out.println("1 - Cadastrar produto");
                    System.out.println("2 - Listar produtos");
                    System.out.println("3 - Atualizar produto");
                    System.out.println("4 - Excluir produto");
                    System.out.println("5 - Voltar");
                    System.out.println("Escolha uma opção:");

                    opcaoProduto = scanner.nextInt();

                    switch (opcaoProduto) {

                        case 1:
                            scanner.nextLine();

                            System.out.println("Nome do produto:");
                            String nome = scanner.nextLine();

                            System.out.println("Descrição do produto:");
                            String descricao = scanner.nextLine();

                            System.out.println("Preço do produto:");
                            double preco = Double.parseDouble(scanner.nextLine().replace(",", "."));

                            Produto produto = new Produto(nome, descricao, preco);

                            ProdutoDAO produtoDAO = new ProdutoDAO();
                            produtoDAO.cadastrar(produto);
                            System.out.println("Produto cadastrado com sucesso!");

                            break;

                        case 2:
                            produtoDAO = new ProdutoDAO();
                            produtoDAO.listar();
                            break;

                        case 3:
                            System.out.println("Digite o ID do produto que deseja atualizar:");
                            int id = scanner.nextInt();
                            scanner.nextLine();
                            System.out.println("Novo nome do produto:");
                            String novoNome = scanner.nextLine();

                            System.out.println("Nova descrição do produto:");
                            String novaDescricao = scanner.nextLine();

                            System.out.println("Novo preço do produto:");
                            double novoPreco = Double.parseDouble(scanner.nextLine().replace(",", "."));
                            produto = new Produto(id, novoNome, novaDescricao, novoPreco);

                            produtoDAO = new ProdutoDAO();
                            produtoDAO.atualizar(produto);
                            System.out.println("Produto atualizado com sucesso!");
                            break;

                        case 4:
                            System.out.println("Digite o ID do produto que deseja excluir:");
                            int idExcluir = scanner.nextInt();
                            produtoDAO = new ProdutoDAO();
                            produtoDAO.deletar(idExcluir);
                            System.out.println("Produto excluído com sucesso!");
                            break;

                        case 5:
                            System.out.println("Voltando ao menu principal...");
                            break;

                        default:
                            System.out.println("Opção inválida!");
                            break;
                    }
                }

                break;
            }

            case 2:
                int opcaoPedido = 0;

                while (opcaoPedido != 5) {
                    System.out.println("===== MENU DE PEDIDOS =====");
                    System.out.println("1 - Cadastrar pedido");
                    System.out.println("2 - Listar pedidos");
                    System.out.println("3 - Atualizar pedido");
                    System.out.println("4 - Excluir pedido");
                    System.out.println("5 - Voltar");
                    System.out.println("Escolha uma opção:");

                    opcaoPedido = scanner.nextInt();

                    switch (opcaoPedido) {
                        case 1:
                            scanner.nextLine();

                            System.out.println("Nome do cliente:");
                            String nomeCliente = scanner.nextLine();

                            System.out.println("ID do produto:");
                            int idProduto = scanner.nextInt();

                            System.out.println("Quantidade:");
                            int quantidade = scanner.nextInt();
                            scanner.nextLine();

                            System.out.println("Digite o CEP do cliente:");
                            String cep = scanner.nextLine().replace("-", "").trim();
                            ViaCepService viaCep = new ViaCepService();

                            Endereco endereco = null;


                            if (endereco == null || endereco.getCep() == null) {
                                System.out.println("CEP não encontrado!");
                                break;
                            }

                            System.out.println("Endereço encontrado:");
                            System.out.println("Rua: " + endereco.getLogradouro());
                            System.out.println("Bairro: " + endereco.getBairro());
                            System.out.println("Cidade: " + endereco.getLocalidade());
                            System.out.println("Estado: " + endereco.getUf());
                            String status = "Pendente";

                            ProdutoDAO produtoDAO = new ProdutoDAO();
                            Produto produto = produtoDAO.buscarPorId(idProduto);

                            if (produto == null) {
                                System.out.println("Produto não encontrado!");
                                break;
                            }
                            Pedido pedido = new Pedido(nomeCliente, produto, quantidade, status);
                            pedido.setCep(endereco.getCep());
                            pedido.setLogradouro(endereco.getLogradouro());
                            pedido.setBairro(endereco.getBairro());
                            pedido.setCidade(endereco.getLocalidade());
                            pedido.setUf(endereco.getUf());

                            PedidoDAO pedidoDAO = new PedidoDAO();
                            pedidoDAO.cadastrar(pedido);
                            System.out.println("Pedido cadastrado com sucesso!");

                            break;

                        case 2:
                            pedidoDAO = new PedidoDAO();
                            pedidoDAO.listar();
                            break;

                        case 3:
                            System.out.println("Digite o ID do pedido que deseja atualizar:");
                            int idPedido = scanner.nextInt();
                            scanner.nextLine();

                            System.out.println("Novo nome do cliente:");
                            String novoNomeCliente = scanner.nextLine();

                            System.out.println("Novo ID do produto:");
                            int novoIdProduto = scanner.nextInt();

                            System.out.println("Nova quantidade:");
                            int novaQuantidade = scanner.nextInt();

                            scanner.nextLine();

                            System.out.println("Novo status do pedido:");
                            String novoStatus = scanner.nextLine();

                            System.out.println("Digite o novo CEP do cliente:");
                            String novoCep = scanner.nextLine().replace("-", "").trim();

                            ViaCepService viaCepAtualizar = new ViaCepService();
                            Endereco novoEndereco = null;

                            try {
                                novoEndereco = viaCepAtualizar.consultarCEP(novoCep);
                            } catch (IllegalArgumentException e) {
                                System.out.println(e.getMessage());
                                break;
                            }

                            if (novoEndereco == null || novoEndereco.getCep() == null) {
                                System.out.println("CEP não encontrado!");
                                break;
                            }

                            System.out.println("Novo endereço encontrado:");
                            System.out.println("Rua: " + novoEndereco.getLogradouro());
                            System.out.println("Bairro: " + novoEndereco.getBairro());
                            System.out.println("Cidade: " + novoEndereco.getLocalidade());
                            System.out.println("Estado: " + novoEndereco.getUf());

                            ProdutoDAO produtoDAOAtualizar = new ProdutoDAO();
                            Produto novoProduto = produtoDAOAtualizar.buscarPorId(novoIdProduto);

                            if (novoProduto == null) {
                                System.out.println("Produto não encontrado!");
                                break;
                            }
                            Pedido pedidoAtualizado = new Pedido(
                                    novoNomeCliente,
                                    novoProduto,
                                    novaQuantidade,
                                    novoStatus
                            );
                            pedidoAtualizado.setCep(novoEndereco.getCep());
                            pedidoAtualizado.setLogradouro(novoEndereco.getLogradouro());
                            pedidoAtualizado.setBairro(novoEndereco.getBairro());
                            pedidoAtualizado.setCidade(novoEndereco.getLocalidade());
                            pedidoAtualizado.setUf(novoEndereco.getUf());

                            pedidoAtualizado.setId(idPedido);
                            pedidoDAO = new PedidoDAO();
                            pedidoDAO.atualizar(pedidoAtualizado);

                            System.out.println("Pedido atualizado com sucesso!");
                            break;

                        case 4:
                            System.out.println("Digite o ID do pedido que deseja excluir:");
                            int idExcluirPedido = scanner.nextInt();

                            pedidoDAO = new PedidoDAO();
                            pedidoDAO.deletar(idExcluirPedido);

                            System.out.println("Pedido excluído com sucesso!");
                            break;

                        case 5:
                            System.out.println("Voltando ao menu principal...");
                            break;

                        default:
                            System.out.println("Opção inválida!");
                            break;
                    }
                }
                    break;

            case 3:
                System.out.println("Encerrando o FoodManager...");
                break;

            default:
                System.out.println("Opção inválida!");
                break;
        }
        }
    }
}
