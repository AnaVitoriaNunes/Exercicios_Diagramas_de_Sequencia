package Exercicio2;

public class Main1 {
    public static void main(String[] args) {
        Produto1 produto = new Produto1("Notebook", 2000.0);
        LinhaDePedido1 linha = new LinhaDePedido1(produto, 2);
        Cliente1 cliente = new Cliente1("Maria Silva", "maria@email.com");
        Pedido1 pedido = new Pedido1(linha, cliente);

        double precoFinal = pedido.calcularPreco();

        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Quantidade: " + linha.getQuantidade());
        System.out.println("Preço final do pedido: R$ " + precoFinal);
    }
}