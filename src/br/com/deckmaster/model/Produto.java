package br.com.deckmaster.model;

public class Produto {
    
    // atributos
    private int id;
    private String nome;
    private String colecao;
    private double preco;
    private int quantidadeEstoque;

    
    public Produto() {
    }
    
    
    public Produto(int id, String nome, String colecao, double preco, int quantidadeEstoque) {
        this.id = id;
        this.nome = nome;
        this.colecao = colecao;
        this.preco = preco;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    // getters e setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getColecao() {
        return colecao;
    }

    public void setColecao(String colecao) {
        this.colecao = colecao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }
}