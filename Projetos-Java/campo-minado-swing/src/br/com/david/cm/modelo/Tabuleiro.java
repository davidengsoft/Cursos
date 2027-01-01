package br.com.david.cm.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Tabuleiro {

    private int linhas;
    private int colunas;
    private int minas;

    private final List<Campo> campos =  new ArrayList<>();

    public Tabuleiro(int linhas, int colunas, int minas) {
        this.linhas = linhas;
        this.colunas = colunas;
        this.minas = minas;

        gerarCampos();
        associarVizinhos();
        sortearMinas();
    }


    private void gerarCampos() {
        for (int linha = 0; linha < linhas; linha++) {
            for (int coluna = 0; coluna < colunas; coluna++) {
                campos.add(new Campo(linha, coluna));
            }
        }
    }

    private void associarVizinhos() {
        for (Campo c1 : campos) {
            for (Campo c2 : campos) {
                c1.adicionarVizingo(c2);
            }
        }

    }

    private void sortearMinas() {
        long minasArmadas = 0;
        Predicate<Campo> minado = Campo::isMinado;

        do {
            int aleatorio = (int) (Math.random() * campos.size());
            campos.get(aleatorio).minar();

            minasArmadas = campos.stream()
                    .filter(minado)
                    .count();

        } while (minasArmadas < minas);
    }

    public void abrir(int linha, int coluna) {

        try {
            campos.parallelStream()
                    .filter(c -> c.getLinha() == linha && c.getColuna() == coluna)
                    .findFirst()
                    .ifPresent(campo -> campo.abrir());
        } catch (Exception e) {
            //FIXME Ajustar a implementação do método abrir
            campos.forEach(campo -> campo.setAberto(true));
            throw e;
        }

    }

    public void alternarMarcacao(int linha, int coluna) {
        campos.parallelStream()
                .filter(c -> c.getLinha() == linha && c.getColuna() == coluna)
                .findFirst()
                .ifPresent(campo -> campo.alternarMarcacao());
    }

    public boolean objetivoAlcancado() {
        return campos.stream().allMatch(c -> c.objetivoAlcancado());
    }

    public void reiniciar() {
        campos.stream().forEach(c -> c.reiniciar());
        sortearMinas();
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        int i = 0;

        builder.append("   ");
        for (int c = 0; c < colunas; c++) {
            builder.append(" ");
            builder.append(c);
            builder.append(" ");

        }

        builder.append("\n");

        for (int linha = 0; linha < linhas; linha++) {
            builder.append(" ");
            builder.append(linha);
            builder.append(" ");

            for (int coluna = 0; coluna < colunas; coluna++) {
                builder.append(" ");
                builder.append(campos.get(i).toString());
                builder.append(" ");
                i++;
            }
            builder.append("\n");
        }

        return builder.toString();
    }



}
