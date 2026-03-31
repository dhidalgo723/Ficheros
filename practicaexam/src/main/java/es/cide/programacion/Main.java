package es.cide.programacion;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionListener;
import java.io.*;

public class Main {

    static File file;
    static JFrame finestra;
    static String data;
    static JTextArea secure, notSecure;
    static JButton desarFinal;

    public static void main(String[] args) {

        finestra = new JFrame("Filtrador de contraseñas");
        try {
            // establecemos el lookAndFeel nimbus
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            // si no se puede se queda con el look and feel por defecto
        } catch (Exception e) {

        }
        finestra = new JFrame("Filtrador de contraseñas");
        finestra.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        finestra.setSize(600, 600);
        finestra.setResizable(false);
        finestra.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        JTextField input = new JTextField();
        finestra.add(input, gbc);
        JButton analitzar = new JButton("Analitzar");
        analitzar.addActionListener(new ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent e) {
                llegir(input.getText());
                desarFinal.setEnabled(true);
            }
        });

        gbc.gridx = 1;
        finestra.add(analitzar, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        JTextField end = new JTextField();
        finestra.add(end, gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        finestra.add(new JLabel("Secure"), gbc);
        gbc.gridx = 1;
        finestra.add(new JLabel("Not secure"), gbc);
        gbc.gridx = 0;
        gbc.gridy = 3;

        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        secure = new JTextArea();
        // hacemos que si el texto supera el borde continúe en la siguiente linea sin
        // necesidad de presionar el salto de linea
        secure.setLineWrap(true);
        // añadimos un scrollpane al main, por defecto este solo aparecerá cuando se
        // necesite
        JScrollPane scrollsec = new JScrollPane(secure);
        finestra.add(scrollsec, gbc);

        gbc.gridx = 1;
        notSecure = new JTextArea();
        // hacemos que si el texto supera el borde continúe en la siguiente linea sin
        // necesidad de presionar el salto de linea
        notSecure.setLineWrap(true);
        // añadimos un scrollpane al main, por defecto este solo aparecerá cuando se
        // necesite
        JScrollPane scrollNotsec = new JScrollPane(notSecure);
        finestra.add(scrollNotsec, gbc);

        desarFinal = new JButton("Desar");
        desarFinal.addActionListener(e -> desar(secure.getText(), new File(end.getText())));
        desarFinal.setEnabled(false);

        gbc.fill = 2;
        gbc.gridy = 4;
        finestra.add(desarFinal, gbc);
        finestra.setVisible(true);
    }

    public static void llegir(String file) {
        file = file.replace("\\", "/");

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            for (String line; (line = br.readLine()) != null;) {
                if (validar(line)) {
                    secure.setText(secure.getText() + "\n" + line);
                } else {
                    notSecure.setText(notSecure.getText() + "\n" + line);
                }
            }
        } catch (Exception e) {
            error(finestra, "Ruta invalida");

        }
    }

    static void error(Frame parent, String text) {
        JDialog error = new JDialog(parent, "Missatge d'error", true);
        error.setSize(300, 150);
        error.setLayout(new BorderLayout());
        error.add(new JLabel(text), BorderLayout.CENTER);
        JButton tancar = new JButton("De acuerdo");
        tancar.addActionListener(e -> error.dispose());
        error.add(tancar, BorderLayout.SOUTH);
        error.setLocationRelativeTo(parent);
        error.setVisible(true);
    }

    static boolean validar(String text) {
        boolean hasUpper = false;
        boolean hasNum = false;
        char characters[];
        if (text.length() >= 8) {
            characters = text.toCharArray();
            for (int i = 0; i < characters.length; i++) {
                if (Character.isDigit(characters[i])) {
                    hasNum = true;
                } else if (Character.isUpperCase(characters[i])) {
                    hasUpper = true;
                }
            }
            if (hasNum == true && hasUpper == true) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    // la funcion desar permite guardar el texto del editor en el archivo pasado por
    // parametro
    public static File desar(String text, File file) {
        // utilizando "try with resource" permite abrir y cerrar el FileOutputStream
        // en seguida que termine el try
        try (FileOutputStream textADesar = new FileOutputStream(file)) {
            // escribimos el archivo
            for (int i = 0; i < text.length(); i++) {
                char caracter = text.charAt(i);
                textADesar.write((byte) caracter);
            }
            // devolvemos el archivo modificado
            return file;
        } catch (Exception e) {
            // en caso de error, el archivo es nulo
            e.printStackTrace();
            return null;
        }
    }

}
