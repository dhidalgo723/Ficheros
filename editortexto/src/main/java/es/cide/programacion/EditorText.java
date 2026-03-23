package es.cide.programacion;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;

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
        // look and feel
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
        }

        // frame
        frame = new JFrame("Editor de Ficheros");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(400, 500);
        frame.setResizable(false);
        frame.setLayout(new BorderLayout());

        // panel
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        // los "inicializo" y/o los defino
        filechooser = new JFileChooser();
        save = new JButton("💾 Desar");
        open = new JButton("📂 Obrir");
        newFile = new JButton("📄 Nou");
        saveas = new JButton("💾➕ Desar com");

        // aqui los añado al panel de barra
        barra.add(newFile);
        barra.add(open);
        barra.add(save);
        barra.add(saveas);

        // JTextArea que ocupa todo el centro
        text = new JTextArea();
        text.setBorder(new EmptyBorder(10, 10, 10, 10));
        text.setLineWrap(true);       // hace salto de linea
        text.setWrapStyleWord(true);  // respeta las palabras al hacer el salto

        // listener para un nuevo archivo
        newFile.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // hacemos que el texto de dentro del archivo se borre
                empty = "";
                text.setText(empty);
            }
        });

        // listener de guardar
        save.addActionListener(e -> Save(false));

        // listener de guardar como
        saveas.addActionListener(e -> Save(true));

        // listener de abrir archivo
        open.addActionListener(e -> Open());

        // Scroll cuando hay mucho texto
        JScrollPane scroll = new JScrollPane(text);

        // Añadimos al frame
        frame.add(barra, BorderLayout.NORTH);
        frame.add(scroll, BorderLayout.CENTER);

        frame.setLocationRelativeTo(null); // para centrarlo
        frame.setVisible(true); // para que se vea
    }

    public static void Open() {
        // mostramos el dialogo para elegir el archivo a abrir
        int selection = filechooser.showOpenDialog(frame);

        // solo continuamos si el usuario ha seleccionado un archivo
        if (selection == JFileChooser.APPROVE_OPTION) {
            file = filechooser.getSelectedFile();

            String texto = "";
            // usamos try-with-resources para cerrar el stream automaticamente
            try (FileInputStream textOpen = new FileInputStream(file)) {
                // cogemos el tamaño del archivo
                int size = textOpen.available();
                // leemos caracter por caracter para ir formando el string
                for (int i = 0; i < size; i++) {
                    texto += (char) textOpen.read();
                }
                // ponemos el texto leido en el editor
                text.setText(texto);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // esta funcion hace que guardemos
    // el booleano de saveas significa si esta guardado antes o no
    public static void Save(boolean saveAs) {
        // si no hay ningun archivo abierto todavia
        if (file == null || saveAs) {
            // muestra el dialog de save
            int selection = filechooser.showSaveDialog(frame);
            // continuamos si el usuario ha cancelado el dialog
            if (selection != JFileChooser.APPROVE_OPTION) {
                return;
            }
            // guardamos el archivo seleccionado en file
            file = filechooser.getSelectedFile();
        }

        // escribimos el contenido del editor en el archivo
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(text.getText());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
