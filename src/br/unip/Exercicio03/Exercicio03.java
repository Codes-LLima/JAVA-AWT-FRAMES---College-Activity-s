package br.unip.Exercicio03;

import br.unip.Exercicio01.Exercicio01;

import javax.lang.model.element.NestingKind;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Exercicio03 extends Frame implements ActionListener {
    Label lbl1, lbl2, resultado;
    TextField txt1, txt2;
    Button btnSomar;

    public Exercicio03(){
        setTitle("Calculadora Simples");
        setSize(400,200);
        setLayout(new FlowLayout());

        lbl1 = new Label("Número 1:");
        txt1 = new TextField(10);

        lbl2 = new Label("\nNúmero 2:");
        txt2 = new TextField(10);

        btnSomar = new Button("Somar");

        resultado = new Label("Resultado: ");

        btnSomar.addActionListener(this);
        add(lbl1);
        add(txt1);
        add(lbl2);
        add(txt2);
        add(btnSomar);
        add(resultado);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e){
                dispose();
            }
        });
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            int n1 = Integer.parseInt(txt1.getText());
            int n2 = Integer.parseInt(txt2.getText());

            int soma = n1 + n2;

            resultado.setText("Resultado: " + soma);
        } catch (NumberFormatException ex) {
            resultado.setText("Digite apenas números!");
        }
    }
    public static void main(String[] args){
        new Exercicio03();
    }


}


