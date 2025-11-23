package Exercicio2;


public class LinhaDePedido1 {
    private Produto1 produto;
    private int quantidade;

    public LinhaDePedido1(Produto1 produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public double obterPreco() {
        return produto.obterValorBase() * quantidade;
    }

    public Produto1 getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }
}
