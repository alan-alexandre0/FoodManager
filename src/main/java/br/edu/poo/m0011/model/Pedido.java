package br.edu.poo.m0011.model;

public class Pedido {

    private int id;
    private String nomeCliente;
    private Produto produto;
    private int quantidade;
    private String status;
    private String cep;
    private String logradouro;
    private String bairro;
    private String cidade;
    private String uf;

    public Pedido(String nomeCliente, Produto produto, int quantidade, String status) {

        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser mior que zero.");
        }

        this.nomeCliente = nomeCliente;
        this.produto = produto;
        this.quantidade = quantidade;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public  Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getStatus() {
        return  status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double calcularValorTotal() {
        return produto.getPreco() * quantidade;
    }

    @Override
    public  String toString() {
        return "ID: " + id +
                "\nCliente: " + nomeCliente +
                "\nProduto: " + produto.getNome() +
                "\nQuantidade: " + quantidade +
                "\nStatus: " + status +
                "\nValor total: R$ " + calcularValorTotal();
    }
    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }
}
