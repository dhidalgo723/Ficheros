package es.cide.programacion;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.UIManager;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;

public class EditorText {

    public static JButton save, open, newFile, saveas;
    public static JLabel label;
    public static JTextArea text;  // ← JTextArea en vez de JTextField
    public static JFrame frame;
    public static String empty;
    public static File file;
    public static JFileChooser filechooser;

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
        }

        // Frame con BorderLayout para controlar bien el espacio
        frame = new JFrame("Editor de Ficheros");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(400, 500);
        frame.setResizable(false);
        frame.setLayout(new BorderLayout());

        // Panel barra NORTH - botones en fila
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        save = new JButton("💾 Desar");
        open = new JButton("📂 Obrir");
        newFile = new JButton("📄 Nou");
        saveas = new JButton("💾➕ Desar com");

        barra.add(newFile);
        barra.add(open);
        barra.add(save);
        barra.add(saveas);

        // JTextArea que ocupa todo el centro
        text = new JTextArea();
        text.setBorder(new EmptyBorder(10, 10, 10, 10));
        text.setLineWrap(true);       // hace salto de linea
        text.setWrapStyleWord(true);  // respeta las palabras al hacer el salto

        newFile.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Obtenemos el texto
                empty = "";
                // Actualizamos la etiqueta con la información de la reserva
                text.setText(empty);
            }
        });

        // listener de guardar
        save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Obtenemos el texto
                empty = new StringBuilder(text.getText()).toString();
                empty = "";
                // Actualizamos la etiqueta con la información de la reserva
                text.setText(empty);
            }
        });

        open.addActionListener(e -> Open());

        // Scroll cuando hay mucho texto
        JScrollPane scroll = new JScrollPane(text);

        // Añadimos al frame
        frame.add(barra, BorderLayout.NORTH);
        frame.add(scroll, BorderLayout.CENTER);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static void Open() {
        int selection = filechooser.showOpenDialog(frame);
        String texto = "";
        char caracter;
        FileInputStream textOpen = null;
        int size;
        if (selection == JFileChooser.APPROVE_OPTION) {
            file = filechooser.getSelectedFile();
        }
        try {
            textOpen = new FileInputStream(file);
            size = textOpen.available();
            for (int i = 0; i < size; i++) {
                caracter = (char) textOpen.read();
                texto += caracter;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            text.setText(texto);
        }
    }
}
