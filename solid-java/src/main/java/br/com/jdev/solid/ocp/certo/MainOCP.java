package br.com.jdev.solid.ocp.certo;

public class MainOCP {
    public static void main(String[] args) {

        System.out.println("=== Natal ===");
        new Carrinho(new DescontoNatal()).finalizar(100);

        System.out.println("\n=== Black Friday ===");
        new Carrinho(new DescontoBlackFriday()).finalizar(100);
    }
}