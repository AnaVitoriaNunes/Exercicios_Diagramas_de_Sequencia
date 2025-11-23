package Exercicio1;

public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto("Notebook", 2000.0);
        LinhaDePedido linha = new LinhaDePedido(produto, 2);
        Cliente cliente = new Cliente("Maria Silva", "maria.silva@email.com");
        Pedido pedido = new Pedido(linha, cliente);

        double precoFinal = pedido.calcularPreco();

        System.out.println("Cliente: " + pedido.getCliente().getNome());
        System.out.println("Email: " + pedido.getCliente().getEmail());
        System.out.println("Produto: " + produto.getNome());
        System.out.println("Quantidade: " + linha.obterQuantidade());
        System.out.println("Preço final do pedido: R$ " + precoFinal);
    }
}