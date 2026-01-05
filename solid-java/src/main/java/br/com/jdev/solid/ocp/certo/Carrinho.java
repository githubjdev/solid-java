package br.com.jdev.solid.ocp.certo;

public class Carrinho {

    private final Desconto desconto;

    public Carrinho(Desconto desconto) {
        this.desconto = desconto;
    }

    public void finalizar(double valor) {
        System.out.println("Finalizando compra...");
        System.out.println("Valor final: " + desconto.calcular(valor));
    }
}