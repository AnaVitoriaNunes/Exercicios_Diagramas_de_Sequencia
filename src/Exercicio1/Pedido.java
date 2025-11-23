package Exercicio1;

public class Pedido {
    private LinhaDePedido linhaDePedido;
    private Cliente cliente;

    public Pedido(LinhaDePedido linhaDePedido, Cliente cliente) {
        this.linhaDePedido = linhaDePedido;
        this.cliente = cliente;
    }

    public double calcularPreco() {
        int quantidade = linhaDePedido.obterQuantidade();
        Produto produto = linhaDePedido.obterProduto();
        double precoBase = produto.obterDetalhesDoPreco();
        double precoTotal = calcularPrecoBase(precoBase, quantidade);
        double desconto = calcularDescontos(precoTotal);
        return precoTotal - desconto;
    }

    private double calcularPrecoBase(double precoBase, int quantidade) {
        return precoBase * quantidade;
    }

    private double calcularDescontos(double precoTotal) {

        return obterInformacaoDeDesconto(precoTotal);
    }

    private double obterInformacaoDeDesconto(double precoTotal) {
        return precoTotal * 0.10; // 10% de desconto
    }

    public Cliente getCliente() {
        return cliente;
    }
}
