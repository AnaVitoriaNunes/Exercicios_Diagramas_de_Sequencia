package Exercicio1;

public class Produto {
    private String nome;
    private double precoBase;

    public Produto(String nome, double precoBase) {
        this.nome = nome;
        this.precoBase = precoBase;
    }

    public double obterDetalhesDoPreco() {
        return precoBase;
    }

    public String getNome() {
        return nome;
    }
}
