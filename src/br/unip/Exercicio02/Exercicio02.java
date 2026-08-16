package br.unip.Exercicio02;

import java.awt.*;
import java.awt.event.*;

public class Exercicio02 extends Frame implements ActionListener {

    private Label mensagem;
    private Label mensagem2;
    private Button botao;
    private Button botao2;
    private int contador = 0;

    public Exercicio02() {
        setTitle("Contador de cliques!!");
        setSize(300, 150);
        setLayout(new FlowLayout());

        mensagem = new Label("Aguardando clique");
        botao = new Button("Atualizar");
        mensagem2 = new Label("Reduzir número de cliques");
        botao2 = new Button("Atualizar");
        botao.addActionListener(this::actionPlus);
        botao2.addActionListener(this::actionMinus);

        add(mensagem);
        add(botao);
        add(mensagem2);
        add(botao2);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }

        });

        setVisible(true);
    }


    public boolean isCounterEqualsZero(int contador) {
        if (contador == 0) {
            mensagem.setText("Contador zerado :C");
            return true;
        } else {
            return false;
        }
    }


    @Override
    public void actionPerformed(ActionEvent e) {}


    public void actionPlus(ActionEvent e) {
        contador++;
        if (!isCounterEqualsZero(contador)) {
            mensagem.setText("     Cliques: " + contador);
        }

    }


    public void actionMinus(ActionEvent e) {
        contador--;
        if (!isCounterEqualsZero(contador)) {
            mensagem.setText("     Cliques: " + contador);
        }
    }


    public static void main(String[] args) {
        new Exercicio02();
    }
}



