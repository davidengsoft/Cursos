package br.com.david.cm;

import br.com.david.cm.modelo.Tabuleiro;

public class Aplicacao {

    public static void main(String[] args) {

        Tabuleiro tabuleiro = new Tabuleiro(6, 6, 6);

        tabuleiro.abrir(5,5);
        tabuleiro.abrir(4,4);
        System.out.println(tabuleiro);
    }
}
