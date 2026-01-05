package br.com.jdev.solid.srp.certo;

public class MainSRP {
    public static void main(String[] args) {

        System.out.println("\n=== SRP CERTO ===");
        OrderServiceCorreto correto = new OrderServiceCorreto(
            new OrderRepository(),
            new EmailService(),
            new Logger()
        );

        correto.processar("cliente@email.com");
    }
}