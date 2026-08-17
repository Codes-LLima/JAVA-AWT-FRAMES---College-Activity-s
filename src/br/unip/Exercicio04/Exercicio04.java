package br.unip.Exercicio04;


import java.awt.*;
import java.awt.event.*;

public class Exercicio04 extends Frame implements ActionListener{

    public Exercicio04() {
        setTitle("Troca de Cor");
        setSize(400,200);
        setLayout(new FlowLayout());

        Button vermelho = new Button("Vermelho");
        Button verde = new Button("Verde");
        Button azul = new Button("Azul");

        vermelho.addActionListener(this);
        verde.addActionListener(this);
        azul.addActionListener(this);

        add(vermelho);
        add(verde);
        add(azul);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e){
                dispose();
            }
        });
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();

        switch (comando){
            case "Vermelho":
                setBackground(Color.RED);
                break;
            case "Verde":
                setBackground(Color.GREEN);
                break;
            case "Azul":
                setBackground(Color.blue);
                break;
        }
    }
    public static void main(String[] args){
        new Exercicio04();
    }
}
