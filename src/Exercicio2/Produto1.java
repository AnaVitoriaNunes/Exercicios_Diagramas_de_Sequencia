package Exercicio2;

public class Produto1 {
    private String nome;
    private double precoBase;

    public Produto1(String nome, double precoBase) {
        this.nome = nome;
        this.precoBase = precoBase;
    }

    public double obterValorBase() {
        return precoBase;
    }

    public String getNome() {
        return nome;
    }
}
