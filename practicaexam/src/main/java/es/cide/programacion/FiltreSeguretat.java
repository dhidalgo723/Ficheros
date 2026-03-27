package es.cide.programacion;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class FiltreSeguretat extends JFrame {

    private JTextField rutaorigen, rutadestino;
    private JTextArea seguras, noseguras;
    private JButton analizar, save;
    private ArrayList<String> listaseguras;

    public FiltreSeguretat() {
        // Configuració de la finestra
        setTitle("Filtre de Seguretat de Passwords");
        setSize(600, 500); // Un poco más ancho para GridBag
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // Cambiamos a GridBagLayout
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // Margen general para todos los componentes
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- FILA 0: Origen ---
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JLabel("Fitxer Origen:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1.0; // Da prioridad de expansión horizontal
        rutaorigen = new JTextField();
        add(rutaorigen, gbc);

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0;
        analizar = new JButton("Analitzar");
        add(analizar, gbc);

        // --- FILA 1: Etiquetas de las áreas ---
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(new JLabel("Segures:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        add(new JLabel("No Segures:"), gbc);

        // --- FILA 2: Áreas de texto (JScrollPane) ---
        gbc.weighty = 1.0; // Permite que las áreas crezcan verticalmente
        gbc.fill = GridBagConstraints.BOTH;

        seguras = new JTextArea();
        seguras.setEditable(false);
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JScrollPane(seguras), gbc);

        noseguras = new JTextArea();
        noseguras.setEditable(false);
        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.gridwidth = 2; // Ocupa dos columnas (la del campo texto y la del botón)
        add(new JScrollPane(noseguras), gbc);

        // --- FILA 3: Destino ---
        gbc.gridwidth = 1; // Resetear el ancho de celdas
        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 3;
        add(new JLabel("Fitxer Destí:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        rutadestino = new JTextField();
        add(rutadestino, gbc);

        gbc.gridx = 2;
        gbc.gridy = 3;
        save = new JButton("Desar");
        save.setEnabled(false);
        add(save, gbc);

        // Lógica
        listaseguras = new ArrayList<>();
        analizar.addActionListener(e -> AnalizeFile());
        save.addActionListener(e -> saveFile());
    }

    // --- MÉTODOS DE LÓGICA (Se mantienen iguales) ---
    private void AnalizeFile() {
        File f = new File(rutaorigen.getText());
        if (!f.exists()) {
            JOptionPane.showMessageDialog(this, "El fitxer no existeix!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        seguras.setText("");
        noseguras.setText("");
        listaseguras.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linia;
            while ((linia = br.readLine()) != null) {
                if (IsSafe(linia)) {
                    seguras.append(linia + "\n");
                    listaseguras.add(linia);
                } else {
                    noseguras.append(linia + "\n");
                }
            }
            save.setEnabled(true);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error llegint el fitxer.");
        }
    }

    private boolean IsSafe(String p) {
        return p.length() >= 8 && p.matches(".*[0-9].*") && p.matches(".*[A-Z].*");
    }

    private void saveFile() {
        String rutaDesti = rutadestino.getText();
        if (rutaDesti.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escriu un nom de fitxer de destí.");
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaDesti))) {
            for (String s : listaseguras) {
                bw.write(s);
                bw.newLine();
            }
            JOptionPane.showMessageDialog(this, "Fitxer desat correctament.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error en desar el fitxer.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FiltreSeguretat().setVisible(true));
    }
}
