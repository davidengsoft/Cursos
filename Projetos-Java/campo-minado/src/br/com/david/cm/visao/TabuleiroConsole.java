package br.com.david.cm.visao;

import br.com.david.cm.excecao.ExplosaoException;
import br.com.david.cm.excecao.SairException;
import br.com.david.cm.modelo.Tabuleiro;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Scanner;

public class TabuleiroConsole {

    private Tabuleiro tabuleiro;
    private Scanner entrada = new Scanner(System.in);
    boolean continuar = true;

    public TabuleiroConsole(Tabuleiro tabuleiro) {
        this.tabuleiro = tabuleiro;

        executarJogo();
    }

    private void executarJogo() {
        try {
            while (continuar) {
                cicloDoJogo();

                System.out.println("Outra partida? (S/n) ");
                String resposta = entrada.nextLine();

                if ("n".equalsIgnoreCase(resposta)) {
                    continuar = false;

                } else {
                    tabuleiro.reiniciar();
                }

            }

        } catch (SairException e) {
            System.out.println("Tchau!!");
        } finally {
            entrada.close();
        }
    }

    private void cicloDoJogo() {

        try {

            while (!tabuleiro.objetivoAlcancado() ) {
                System.out.println(tabuleiro);

                String digitado = capturarValorDigitado("digite (x, y): ");

                Iterator<Integer> xy = Arrays.stream(digitado.split(","))
                        .map(e -> Integer.parseInt(e.trim()))
                        .iterator();

                digitado = capturarValorDigitado("\n1 - Abrir \n2 - (Des)marcar");

                if (digitado.equals("1")) {
                    tabuleiro.abrir(xy.next(), xy.next());

                } else if (digitado.equals("2")) {
                    tabuleiro.alternarMarcacao(xy.next(), xy.next());

                } else {
                    throw new SairException();
                }

            }


            System.out.println("\n*============*");
            System.out.println("Você ganhou");
            System.out.println("*============*");

            System.out.println(tabuleiro);

        } catch (ExplosaoException e) {

            System.out.println("\n*------------*");
            System.out.println("Você perdeu");
            System.out.println("*------------*");

            System.out.println(tabuleiro);


        }
    }

    private String capturarValorDigitado(String texto) {
        System.out.println(texto);
        String digitado = entrada.nextLine();

        if ("sair".equalsIgnoreCase(digitado)) {
            throw new SairException();
        }

        return digitado;
    }
}
