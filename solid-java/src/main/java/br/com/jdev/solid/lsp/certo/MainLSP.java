package br.com.jdev.solid.lsp.certo;

public class MainLSP {
    public static void main(String[] args) {
        AveVoadora ave = new Andorinha();
        ave.voar();

        Pinguim p = new Pinguim();
        p.nadar();
    }
}