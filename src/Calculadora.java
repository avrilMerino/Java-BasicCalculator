import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class Calculadora extends JFrame {
    public Calculadora() {
        int introducido = 0;
        setTitle("Calculadora");
        setSize(450,500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

//Parte Superior
        JPanel pnlSuperior = new JPanel();
        pnlSuperior.setLayout(new BoxLayout(pnlSuperior, BoxLayout.X_AXIS));
        JTextField texto = new JTextField("0");
        texto.setHorizontalAlignment(JTextField.RIGHT);
        texto.setFont(new Font("SansSerif", Font.PLAIN, 48));
        pnlSuperior.add(texto);
        add(pnlSuperior, BorderLayout.NORTH);

//Centro
        JPanel pnlCentral = new JPanel();
        pnlCentral.setLayout(new GridLayout(4, 4, 10, 10));
        String [] botones = {
                "7", "8", "9", "/",
                "4", "5", "6", "x",
                "1", "2", "3", "-",
                "C", "0", "=", "+"
        };

        ActionListener aclisnumeros = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JButton botonPulsado = (JButton) e.getSource();
                String textoBoton = botonPulsado.getText();
                String actual = texto.getText();

                if (textoBoton.equals("=")) {
                    int resultadoOperacion;
                    int a, b;

                    if (actual.contains("+")) {
                        String[] filaOperacion = actual.split("\\+");
                        a = Integer.parseInt(filaOperacion[0]);
                        b = Integer.parseInt(filaOperacion[1]);
                        resultadoOperacion = a + b;
                        texto.setText(String.valueOf(resultadoOperacion));
                    } else if (actual.contains("-")) {
                        String[] filaOperacion = actual.split("\\-");
                        a = Integer.parseInt(filaOperacion[0]);
                        b = Integer.parseInt(filaOperacion[1]);
                        resultadoOperacion = a - b;
                        texto.setText(String.valueOf(resultadoOperacion));
                    } else if (actual.contains("x")) {
                        String[] filaOperacion = actual.split("x");
                        a = Integer.parseInt(filaOperacion[0]);
                        b = Integer.parseInt(filaOperacion[1]);
                        resultadoOperacion = a * b;
                        texto.setText(String.valueOf(resultadoOperacion));
                    } else if (actual.contains("/")) {
                        String[] filaOperacion = actual.split("/");
                        a = Integer.parseInt(filaOperacion[0]);
                        b = Integer.parseInt(filaOperacion[1]);
                        if (b == 0) {
                            texto.setText("Vuelve a primaria");
                        } else {
                            resultadoOperacion = a / b;
                            texto.setText(String.valueOf(resultadoOperacion));
                        }
                    }

                } else {
                    if (actual.equals("0")) {
                        texto.setText(textoBoton);
                    } else {
                        texto.setText(actual + textoBoton);
                    }
                }
            }
        };
        Map<String, JButton> botonesTeclado  = new HashMap<>();
        for(String boton : botones){
            JButton botonGeneral = new JButton(boton);
            botonGeneral.addActionListener(aclisnumeros);
            pnlCentral.add(botonGeneral);
            botonesTeclado.put(boton, botonGeneral);
            botonGeneral.setBackground(Color.PINK);
        }
        for(int i = 0; i <= 9; i++){

        }


        add(pnlCentral);
//Texto  Inferior
        JPanel pnlInferior = new JPanel();
        JLabel txtInferior = new JLabel("IES ORETANIA");
        txtInferior.setHorizontalAlignment(JLabel.CENTER);
        pnlInferior.add(txtInferior);
        add(pnlInferior, BorderLayout.SOUTH);

        setVisible(true);
    }
}
