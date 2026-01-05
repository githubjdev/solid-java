package br.com.jdev.solid.isp.certo;

public class MainISP {
    public static void main(String[] args) {
        Programador dev = new DesenvolvedorBackend();
        dev.programar();

        Cozinheiro chef = new Chef();
        chef.cozinhar();
    }
}