/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.produto.model;

/**
 *
 * @author GABRIELDORNELLESDEAL
 */
public class Produto {
   // Colunas da tabela
    private int id;
    private String nome;
    private double preco;  // Novo campo para o preço
    private String setor;  // Novo campo para o setor

    // Construtor vazio
    public Produto() {
    }

    // Construtor para criar um novo produto sem id ainda
    public Produto(String nome, double preco, String setor) {
        this.nome = nome;
        this.preco = preco;
        this.setor = setor;
    }

    // Construtor para quando vem do banco já com id
    public Produto(int id, String nome, double preco, String setor) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.setor = setor;
    }

    // Getter e Setter do id
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter e Setter do nome
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // Getter e Setter do preco
    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    // Getter e Setter do setor
    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }
}
