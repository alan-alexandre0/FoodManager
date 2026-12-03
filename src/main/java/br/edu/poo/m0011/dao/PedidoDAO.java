package br.edu.poo.m0011.dao;

import br.edu.poo.m0011.database.Conexao;
import br.edu.poo.m0011.model.Pedido;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class PedidoDAO {

    public void cadastrar(Pedido pedido) {
        String sql = "INSERT INTO pedidos (nome_cliente, produto_id, quantidade, status, cep, logradouro, bairro, cidade, uf) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, pedido.getNomeCliente());
            stmt.setInt(2, pedido.getProduto().getId());
            stmt.setInt(3, pedido.getQuantidade());
            stmt.setString(4, pedido.getStatus());
            stmt.setString(5, pedido.getCep());
            stmt.setString(6, pedido.getLogradouro());
            stmt.setString(7, pedido.getBairro());
            stmt.setString(8, pedido.getCidade());
            stmt.setString(9, pedido.getUf());
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void listar() {
        String sql = "SELECT * FROM pedidos";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nomeCliente = rs.getString("nome_cliente");
                int produtoId = rs.getInt("produto_id");
                int quantidade = rs.getInt("quantidade");
                String status = rs.getString("status");

                System.out.println("--------------------");
                System.out.println("ID: " + id);
                System.out.println("Cliente: " + nomeCliente);
                System.out.println("ID do Produto: " + produtoId);
                System.out.println("Quantidade: " + quantidade);
                System.out.println("Status: " + status);

                System.out.println("CEP: " + rs.getString("cep"));
                System.out.println("Rua: " + rs.getString("logradouro"));
                System.out.println("Bairro: " + rs.getString("bairro"));
                System.out.println("Cidade: " + rs.getString("cidade"));
                System.out.println("Estado: " + rs.getString("uf"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void atualizar(Pedido pedido) {
        String sql = "UPDATE pedidos SET nome_cliente = ?, produto_id = ?, quantidade = ?, status = ?, cep = ?, logradouro = ?, bairro = ?, cidade = ?, uf = ? WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, pedido.getNomeCliente());
            stmt.setInt(2, pedido.getProduto().getId());
            stmt.setInt(3, pedido.getQuantidade());
            stmt.setString(4, pedido.getStatus());
            stmt.setString(5, pedido.getCep());
            stmt.setString(6, pedido.getLogradouro());
            stmt.setString(7, pedido.getBairro());
            stmt.setString(8, pedido.getCidade());
            stmt.setString(9, pedido.getUf());
            stmt.setInt(10, pedido.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void deletar(int id) {
        String sql = "DELETE FROM pedidos WHERE id = ?";

        try (Connection conexao = Conexao.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
