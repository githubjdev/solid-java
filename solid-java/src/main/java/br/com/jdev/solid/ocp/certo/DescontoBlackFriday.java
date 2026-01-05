package br.com.jdev.solid.ocp.certo;

public class DescontoBlackFriday implements Desconto {
    public double calcular(double valor) {
        return valor * 0.5;
    }
}