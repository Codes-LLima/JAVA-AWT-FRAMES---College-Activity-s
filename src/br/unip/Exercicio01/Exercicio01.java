package br.unip.Exercicio01;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;


public class Exercicio01 extends Frame implements ActionListener {
    Button botao;

    public Exercicio01(){
        setTitle("Meu primeiro AWT");
        setSize(300,200);
        setLayout(new FlowLayout());

        botao = new Button("Clique aqui!");
        botao.addActionListener(this);

        add(botao);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e){
                dispose();
            }
        });

        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("Botão pressionado.");
    }

    public static void main(String[] args){
        new Exercicio01();
    }


}
