/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.produto.app;

import br.com.produto.model.Produto;
import br.com.produto.dao.produtoDAO;

import java.util.Scanner;

/**
 *
 * @author GABRIELDORNELLESDEAL
 */
public class Main {
   public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        produtoDAO dao = new produtoDAO();
        
        System.out.println("Quantos produtos deseja cadastrar?");
        int quantidade = scanner.nextInt();
        scanner.nextLine();  // Consumir a quebra de linha após o número
        
        for (int i = 1; i <= quantidade; i++) {
            System.out.println("Digite o nome do produto " + i + " :");
            String nome = scanner.nextLine();
            
            System.out.println("Digite o preço do produto " + i + " :");
            double preco = scanner.nextDouble();
            scanner.nextLine();  // Consumir a quebra de linha após o número
            
            System.out.println("Digite o setor do produto " + i + " :");
            String setor = scanner.nextLine();
            
            // Criando o objeto Produto com os dados informados
            Produto produto = new Produto(nome, preco, setor);
            
            // Cadastrar o produto
            dao.cadastrar(produto);
        }
        
        System.out.println("\n=== PRODUTOS CADASTRADOS ===");
        dao.listar().forEach(produto -> {
            System.out.println(produto.getId() + " - " + produto.getNome() + " - Preço: " + produto.getPreco() + " - Setor: " + produto.getSetor());
        });
        
        scanner.close();
    }
}
