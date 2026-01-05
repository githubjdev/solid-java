package br.com.jdev.solid.srp.errado;

public class MainSRP {
	public static void main(String[] args) {

		System.out.println("=== SRP ERRADO ===");
		OrderServiceErrado errado = new OrderServiceErrado();
		errado.salvarPedido();
		errado.enviarEmailConfirmacao();

	}
}