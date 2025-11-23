package Exercicio2;

public class Cliente1 {
    private String nome;
    private String email;

    public Cliente1(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public double obterValorComDesconto(Pedido1 pedido, double valorBase) {
        //desconto de 10% para todos os clientes
        return valorBase * 0.10;
    }

    public String getNome() {
        return nome;
    }
}
