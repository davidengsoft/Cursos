package exercicios.src.swing;

import javax.swing.*;
import java.awt.*;


public class Observador {

    public static void main(String[] args) {

        JFrame janela = new JFrame("Observador");

        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setSize(600,600);
        janela.setLayout(new FlowLayout()); //
        janela.setLocationRelativeTo(null); // centralizar na tela do computador

        JButton botao = new JButton("Clicar!!");
        janela.add(botao);

        botao.addActionListener(e -> {
            System.out.println("Evento ocorreu!!!");
        });

        janela.setVisible(true);



    }
}
