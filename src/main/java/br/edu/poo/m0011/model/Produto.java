package br.edu.poo.m0011.model;

public class Produto {

    private int id;
    private String nome;
    private String descricao;
    private double preco;

    public Produto(String nome, String descricao, double preco) throws IllegalAccessException {
        if (preco <= 0) {
            throw new IllegalArgumentException("O preço deve ser maior que zero.");
        }

        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
    }

    public Produto(int id, String nome, String descricao, double preco) throws IllegalAccessException {
        this(nome, descricao, preco);
        this.id = id;
    }


    @Override
    public String toString() {
        return "ID: " + id +
                "\nNome: " + nome +
                "\nDescrição: " + descricao +
                "\nPreço: R$ " + preco;
    }

    public double getPreco() {
        return preco;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
}
