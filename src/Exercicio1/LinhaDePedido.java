package Exercicio1;

public class LinhaDePedido {
    private Produto produto;
    private int quantidade;

    public LinhaDePedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public int obterQuantidade() {
        return quantidade;
    }

    public Produto obterProduto() {
        return produto;
    }
}
