/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.produto.dao;

    import br.com.produto.config.ConnectionFactory;
import br.com.produto.model.Produto;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author GABRIELDORNELLESDEAL
 */
public class produtoDAO {
  // CREATE: inserir o produto no banco
    public void cadastrar(Produto produto) {
        // SQL com ? (parâmetro) para evitar SQL injection
        String sql = "INSERT INTO produtos (nome, preco, setor) VALUES (?, ?, ?)";

        // Tratamento de possíveis erros | no caso fecha automaticamente a conexão e o statement
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Troca os ? pelos valores do produto
            stmt.setString(1, produto.getNome());   // Nome do produto
            stmt.setDouble(2, produto.getPreco());  // Preço do produto
            stmt.setString(3, produto.getSetor());  // Setor do produto

            // Executa o INSERT (podemos utilizar o executeUpdate para INSERT/UPDATE/DELETE)
            stmt.executeUpdate();

        } catch (Exception e) {
            // Se der erro, mostramos uma mensagem clara
            throw new RuntimeException("Erro ao cadastrar produto", e);
        }
    }

    // READ: listar todos os produtos
    public List<Produto> listar() {
        // SQL para buscar todos os produtos com id, nome, preco e setor
        String sql = "SELECT id, nome, preco, setor FROM produtos";

        // Lista que vamos devolver preenchida
        List<Produto> produtos = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            // Enquanto tiver linha no resultado
            while (rs.next()) {
                // Pega os dados da linha atual
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                double preco = rs.getDouble("preco");
                String setor = rs.getString("setor");

                // Monta um objeto Produto com os dados
                Produto produto = new Produto(id, nome, preco, setor);

                // Adiciona na lista
                produtos.add(produto);
            }

        } catch (Exception e) {
            throw new RuntimeException("Erro ao listar produto", e);
        }

        // Devolve a lista pronta
        return produtos;
    }
}
