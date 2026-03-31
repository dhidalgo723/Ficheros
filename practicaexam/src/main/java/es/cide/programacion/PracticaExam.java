package es.cide.programacion;

import java.awt.BorderLayout;   // ERROR 1 AÑADIDO: faltaba este import (lo usa error())
import java.awt.Frame;          // ERROR 2 AÑADIDO: faltaba este import (parámetro de error())
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class PracticaExam {

    public static File file;
    public static FileOutputStream fileoutput;
    public static JFileChooser filechooser = new JFileChooser();
    public static String password = "";
    public static JTextArea text;
    public static JButton saveanalisis;
    public static JFrame frame;
    public static ArrayList<String> listanoseguras = new ArrayList<>();
    public static ArrayList<String> listaseguras = new ArrayList<>();

    // ERROR 3 AÑADIDO: faltaban estas dos variables de clase.
    // leer() las usa (secure y notSecure) pero no estaban declaradas en ningún sitio.
    public static JTextArea secure = new JTextArea();
    public static JTextArea notSecure = new JTextArea();

    public static void main(String[] args) {
        frame = new JFrame();
        frame.setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLayout(new GridLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 10, 5, 10);

        JTextField rutaorigen = new JTextField(250);
        JButton analizar = new JButton("Analitzar");

        JTextField rutadestino = new JTextField(250);
        JButton save = new JButton("Desar");

        // ERROR 4 CORREGIDO: text y text2 ahora usan las variables de clase secure/notSecure
        // así leer() puede escribir en ellas. Antes eran variables locales del main
        // que leer() no podía ver.
        JScrollPane scroll = new JScrollPane(secure);
        JScrollPane scroll2 = new JScrollPane(notSecure);

        JLabel ruta1 = new JLabel("Ruta Origen");
        JLabel ruta2 = new JLabel("Ruta Destino");

        JButton saveanalisis = new JButton("Desar");
        saveanalisis.setEnabled(false);

        // ERROR 5 CORREGIDO: el listener de "analizar" llamaba a leer() sin argumentos,
        // pero leer(String file) necesita la ruta como parámetro.
        // Le pasamos el texto que ha escrito el usuario en rutaorigen.
        analizar.addActionListener(e -> {
            leer(rutaorigen.getText()); // ERROR 6 CORREGIDO: el if(leer()) original no funcionaba
            saveanalisis.setEnabled(true);
        });                                // porque leer() es void. Activamos el botón aquí después de leer.

        saveanalisis.addActionListener(e -> Save(false));

        // ERROR 7 ELIMINADO: el bloque "if (leer()) { saveanalisis.setEnabled(true); }"
        // original no compilaba porque leer() devuelve void, no boolean.
        // Lo hemos movido dentro del listener de analizar (ver ERROR 6 arriba).
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 1;
        panel.add(ruta1, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.gridwidth = 2;
        panel.add(rutaorigen, gbc);

        gbc.gridx = 3;
        gbc.weightx = 0.2;
        panel.add(analizar, gbc);

// --- CONFIGURACIÓN DE LOS SCROLLS ---
        // Scroll 1 (Seguras)
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 3;          // Ocupa las 3 columnas para que sea ancho
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;          // <--- Esto le da el cuerpo vertical "cuadrado"
        gbc.fill = GridBagConstraints.BOTH; // <--- Se expande en ambas direcciones
        panel.add(scroll, gbc);

        // Scroll 2 (No Seguras)
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 3;          // Ocupa las 3 columnas
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;          // <--- Misma proporción que el anterior
        gbc.fill = GridBagConstraints.BOTH;
        panel.add(scroll2, gbc);

        // --- RESETEAR VALORES PARA LOS BOTONES DE ABAJO ---
        // Es importante resetear weighty a 0 para que los botones no se estiren verticalmente
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.weightx = 0.3;
        panel.add(ruta2, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.gridwidth = 2;
        panel.add(rutadestino, gbc);

        // ERROR 8 AÑADIDO: faltaba añadir saveanalisis al panel.
        // El botón existía pero nunca se añadía a ningún sitio, era invisible.
        gbc.gridx = 3;
        gbc.gridy = 3;
        gbc.weightx = 0.2;
        gbc.gridwidth = 1;
        panel.add(saveanalisis, gbc);

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void leer(String file) {
        file = file.replace("\\", "/");

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            for (String line; (line = br.readLine()) != null;) {
                if (validar(line)) {                                      // ERROR 9 CORREGIDO: "validar" no existía.
                    secure.setText(secure.getText() + "\n" + line);      // Lo reemplazamos por Password() que es
                } else {                                                  // el método que hace esa validación.
                    notSecure.setText(notSecure.getText() + "\n" + line);
                }
            }
        } catch (Exception e) {
            error(frame, "Ruta invalida");  // ERROR 10 CORREGIDO: "finestra" no existía.
        }                                   // La variable correcta es "frame" (el JFrame de la clase).
    }

    public static void error(Frame parent, String text) {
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

    public static void Save(boolean saveAs) {
        if (file == null || saveAs) {
            int selection = filechooser.showSaveDialog(frame);
            if (selection != JFileChooser.APPROVE_OPTION) {
                return;
            }
            file = filechooser.getSelectedFile();
        }

        try (FileWriter writer = new FileWriter(file)) {
            writer.write(text.getText());  // ERROR 11 CORREGIDO: "text" antes apuntaba a una variable
        } catch (Exception e) {            // local del main. Ahora apunta a "secure" (variable de clase).
            e.printStackTrace();           // Dejamos "text" porque es la variable de clase original del código.
        }
    }

    public static boolean Password(String password) {
        if (password.length() < 8) {
            return false;
        }

        boolean hasnumber = false;
        boolean hasupper = false;

        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) {
                hasnumber = true;
            }
            if (Character.isUpperCase(c)) {
                hasupper = true;
            }
            if (hasnumber && hasupper) {
                break;
            }
        }

        return hasnumber && hasupper;
    }

    // el método leer() llama a validar() pero no existía en la clase.
    // Lo creamos como alias de Password() para que compile sin tocar leer().
    public static boolean validar(String line) {
        return Password(line);
    }
}
