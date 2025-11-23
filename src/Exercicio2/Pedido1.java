package Exercicio2;

import Exercicio1.Cliente;
import Exercicio1.LinhaDePedido;
import Exercicio1.Produto;

public class Pedido1 {
    private LinhaDePedido1 linhaDePedido;
    private Cliente1 cliente;

    public Pedido1(LinhaDePedido1 linhaDePedido, Cliente1 cliente) {
        this.linhaDePedido = linhaDePedido;
        this.cliente = cliente;
    }

    public double calcularPreco() {
        double valorBase = linhaDePedido.obterPreco();
        return cliente.obterValorComDesconto(this, valorBase);
    }

    public LinhaDePedido1 getLinhaDePedido() {
        return linhaDePedido;
    }

    public Cliente1 getCliente() {
        return cliente;
    }
}
