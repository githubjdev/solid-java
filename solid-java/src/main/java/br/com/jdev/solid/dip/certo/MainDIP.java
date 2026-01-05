package br.com.jdev.solid.dip.certo;

public class MainDIP {
    public static void main(String[] args) {

        Sistema sistemaMySQL = new Sistema(new MySQL());
        sistemaMySQL.iniciar();

        Sistema sistemaPostgres = new Sistema(new PostgreSQL());
        sistemaPostgres.iniciar();
    }
}