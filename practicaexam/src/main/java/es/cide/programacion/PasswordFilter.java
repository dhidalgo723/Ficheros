package es.cide.programacion;

// Importem les classes necessàries de Java
// java.awt = Abstract Window Toolkit, les classes bàsiques de gràfics
import java.awt.BorderLayout;   // Layout que divideix l'espai en Nord/Sud/Est/Oest/Centre
import java.awt.Color;          // Per definir colors RGB
import java.awt.Cursor;         // Per canviar el cursor del ratolí (ex: maneta en botons)
import java.awt.Font;           // Per definir tipus de lletra, mida i estil
import java.awt.GridBagConstraints; // Regles de posicionament del GridBagLayout
import java.awt.GridBagLayout;      // Layout flexible que col·loca elements en graella
import java.awt.GridLayout;         // Layout en graella simple (files x columnes)
import java.awt.Insets;             // Marges interiors (padding) dels components
import java.io.BufferedReader; // Llegeix fitxers de text línia per línia (eficient)
import java.io.File;           // Representa un fitxer o directori al disc
import java.io.FileReader;     // Obre un fitxer de text per llegir-lo
import java.io.FileWriter;     // Obre un fitxer de text per escriure-hi
import java.io.IOException;    // Excepció que es llança si hi ha errors d'E/S
import java.io.PrintWriter;    // Facilita escriure línies de text (té println)
import java.util.ArrayList; // Llista dinàmica (com un array però que creix sol)

import javax.swing.BorderFactory; // Fàbrica de vores/marcs decoratius per panels
import javax.swing.JButton;       // Botó clicable
import javax.swing.JFrame;        // La finestra principal de l'aplicació
import javax.swing.JLabel;        // Text estàtic, no editable
import javax.swing.JOptionPane;   // Diàlegs emergents (errors, avisos, confirmacions)
import javax.swing.JPanel;        // Contenidor transparent per agrupar components
import javax.swing.JScrollPane;   // Afegeix barres de scroll a un component
import javax.swing.JTextArea;     // Àrea de text gran, pot tenir múltiples línies
import javax.swing.JTextField;    // Camp de text d'una sola línia
import javax.swing.SwingUtilities; // Utilitats de Swing (ex: executar al thread correcte)
import javax.swing.UIManager;      // Gestiona l'aspecte visual (look & feel)
import javax.swing.border.TitledBorder; // Vora amb títol de text

/**
 * Classe principal de l'aplicació. Estén JFrame → és una finestra gràfica de
 * Swing. Tot el codi (interfície + lògica) viu dins aquesta classe.
 */
public class PasswordFilter extends JFrame {

    // =========================================================================
    // ATRIBUTS (variables de classe)
    // Es declaren aquí fora dels mètodes perquè els necessitem
    // des de múltiples mètodes (construirUI, analitzarFitxer, desarFitxer...)
    // =========================================================================
    // Camps de text on l'usuari escriu els camins dels fitxers
    private JTextField txtFitxerOrigen; // Fitxer que es vol llegir/analitzar
    private JButton btnAnalitzar;       // Botó per llançar l'anàlisi

    private JTextField txtFitxerDesti;  // Fitxer on es desaran les contrasenyes segures
    private JButton btnDesar;           // Botó per desar (s'activa després d'analitzar)

    // Àrees de text on es mostren els resultats classificats
    private JTextArea areaSegures;      // Mostra contrasenyes que han passat el filtre
    private JTextArea areaNoSegures;    // Mostra contrasenyes que NO han passat el filtre

    // ArrayList: llistes que creixen dinàmicament mentre llegim el fitxer
    // Les necessitem per poder escriure-les després al fitxer de destí
    private final java.util.List<String> llistaSegures = new ArrayList<>();
    private final java.util.List<String> llistaNoSegures = new ArrayList<>();

    // =========================================================================
    // CONSTRUCTOR
    // S'executa automàticament quan fem: new PasswordFilter()
    // Configura les propietats bàsiques de la finestra i construeix la UI
    // =========================================================================
    public PasswordFilter() {
        super("Filtre de Seguretat de Passwords"); // Títol de la barra de la finestra
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Al tancar la finestra, surt del programa
        setResizable(false); // L'usuari NO pot redimensionar la finestra amb el ratolí

        construirUI(); // Crida al mètode que crea tots els components visuals
        pack();        // Ajusta automàticament la mida de la finestra al seu contingut
        setLocationRelativeTo(null); // Col·loca la finestra al centre de la pantalla (null = centre)
    }

    // =========================================================================
    // MÈTODE: construirUI
    // Crea i col·loca tots els components gràfics dins la finestra.
    // S'organitza en dues parts: panelFitxers (dalt) i panelArees (centre).
    // =========================================================================
    private void construirUI() {

        // --- Panel principal: conté tot, amb marges de 15px als 4 costats ---
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        // createEmptyBorder(top, left, bottom, right) → padding exterior
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelPrincipal.setBackground(new Color(245, 247, 250)); // Gris molt clar

        // -----------------------------------------------------------------
        // PANEL SUPERIOR: camps per introduir els camins dels fitxers
        // Usa GridBagLayout → permet alinear components en files i columnes
        // amb control precís de mides i marges
        // -----------------------------------------------------------------
        JPanel panelFitxers = new JPanel(new GridBagLayout());
        panelFitxers.setBackground(new Color(245, 247, 250));
        // Afegim una vora decorativa amb títol "Fitxers" de color blau
        panelFitxers.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(100, 149, 237), 1, true), // Línia blava arrodonida
                "Fitxers", // Text del títol
                TitledBorder.LEFT, // Alineació del títol: esquerra
                TitledBorder.TOP, // Posició del títol: a dalt
                new Font("SansSerif", Font.BOLD, 12), // Font del títol
                new Color(100, 149, 237)));  // Color del títol (blau)

        // GridBagConstraints: objecte que defineix com es col·loca cada component
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Marge de 5px al voltant de cada component
        gbc.fill = GridBagConstraints.HORIZONTAL; // Els components s'estiren horitzontalment

        // --- Fila 0: etiqueta + camp + botó per al fitxer origen ---
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0; // Columna 0, fila 0, amplada fixa
        panelFitxers.add(new JLabel("Fitxer d'origen:"), gbc);

        txtFitxerOrigen = new JTextField(30); // Camp de text, 30 caràcters d'ample
        gbc.gridx = 1;
        gbc.weightx = 1.0;    // Columna 1, weightx=1 → s'estira per omplir l'espai
        panelFitxers.add(txtFitxerOrigen, gbc);

        btnAnalitzar = new JButton("Analitzar");
        estilBoto(btnAnalitzar, new Color(70, 130, 180)); // Aplica estil blau
        gbc.gridx = 2;
        gbc.weightx = 0; // Columna 2, amplada fixa (no s'estira)
        panelFitxers.add(btnAnalitzar, gbc);

        // --- Fila 1: etiqueta + camp + botó per al fitxer destí ---
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0; // Ara estem a la fila 1
        panelFitxers.add(new JLabel("Fitxer de destí:"), gbc);

        txtFitxerDesti = new JTextField(30);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        panelFitxers.add(txtFitxerDesti, gbc);

        btnDesar = new JButton("Desar");
        estilBoto(btnDesar, new Color(60, 179, 113)); // Aplica estil verd
        btnDesar.setEnabled(false); // IMPORTANT: desactivat fins que s'analitzi el fitxer
        gbc.gridx = 2;
        gbc.weightx = 0;
        panelFitxers.add(btnDesar, gbc);

        // -----------------------------------------------------------------
        // PANEL CENTRAL: les dues àrees de text, una al costat de l'altra
        // GridLayout(1, 2, 12, 0) → 1 fila, 2 columnes, 12px entre columnes
        // -----------------------------------------------------------------
        JPanel panelArees = new JPanel(new GridLayout(1, 2, 12, 0));
        panelArees.setBackground(new Color(245, 247, 250));

        // --- Àrea SEGURES (fons verd clar) ---
        areaSegures = new JTextArea(14, 22); // 14 files, 22 columnes de mida inicial
        areaSegures.setEditable(false);      // L'usuari NO pot editar el contingut
        areaSegures.setFont(new Font("Monospaced", Font.PLAIN, 13)); // Font de consola (tots els caràcters iguals d'ample)
        areaSegures.setBackground(new Color(240, 255, 240)); // Verd molt clar
        JScrollPane scrollSegures = new JScrollPane(areaSegures); // Emboliquem amb scroll
        // panelAmbEtiqueta: mètode auxiliar que afegeix un títol de color sobre l'àrea
        JPanel panelSegures = panelAmbEtiqueta("✔  Contrasenyes Segures", scrollSegures, new Color(60, 179, 113));
        panelArees.add(panelSegures);

        // --- Àrea NO SEGURES (fons vermell clar) ---
        areaNoSegures = new JTextArea(14, 22);
        areaNoSegures.setEditable(false);
        areaNoSegures.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaNoSegures.setBackground(new Color(255, 240, 240)); // Vermell molt clar
        JScrollPane scrollNoSegures = new JScrollPane(areaNoSegures);
        JPanel panelNoSegures = panelAmbEtiqueta("✘  Contrasenyes No Segures", scrollNoSegures, new Color(205, 92, 92));
        panelArees.add(panelNoSegures);

        // -----------------------------------------------------------------
        // COMPOSICIÓ FINAL: afegim els panels al panel principal
        // BorderLayout.NORTH → dalt (camps de fitxers)
        // BorderLayout.CENTER → centre (àrees de text, ocupa la resta d'espai)
        // -----------------------------------------------------------------
        panelPrincipal.add(panelFitxers, BorderLayout.NORTH);
        panelPrincipal.add(panelArees, BorderLayout.CENTER);

        setContentPane(panelPrincipal); // Establim el panel principal com a contingut de la finestra

        // -----------------------------------------------------------------
        // LISTENERS (escoltadors d'events)
        // addActionListener: registra una acció que s'executa quan es clica el botó
        // "e -> mètode()" és una lambda (funció anònima curta)
        // -----------------------------------------------------------------
        btnAnalitzar.addActionListener(e -> analitzarFitxer());
        btnDesar.addActionListener(e -> desarFitxer());
    }

    // =========================================================================
    // MÈTODE AUXILIAR: panelAmbEtiqueta
    // Crea un JPanel que conté:
    //   - Una etiqueta (JLabel) de color a la part de dalt
    //   - Un JScrollPane (l'àrea de text amb scroll) al centre
    // S'usa per donar títol visual a cada àrea de text
    // =========================================================================
    private JPanel panelAmbEtiqueta(String text, JScrollPane scroll, Color color) {
        JPanel panel = new JPanel(new BorderLayout(0, 4)); // 4px entre l'etiqueta i l'àrea
        panel.setBackground(new Color(245, 247, 250));

        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(color); // Color del text de l'etiqueta
        label.setBorder(BorderFactory.createEmptyBorder(0, 2, 0, 0)); // Petit marge esquerre

        scroll.setBorder(BorderFactory.createLineBorder(color, 1, true)); // Vora del color corresponent

        panel.add(label, BorderLayout.NORTH);  // Etiqueta a dalt
        panel.add(scroll, BorderLayout.CENTER); // Àrea de text al centre
        return panel;
    }

    // =========================================================================
    // MÈTODE AUXILIAR: estilBoto
    // Aplica un estil visual uniforme als botons (color de fons, text blanc,
    // font, vora i cursor de maneta)
    // Rep el botó i el color com a paràmetres per reutilitzar-lo
    // =========================================================================
    private void estilBoto(JButton btn, Color color) {
        btn.setBackground(color);             // Color de fons del botó
        btn.setForeground(Color.WHITE);       // Text del botó en blanc
        btn.setFocusPainted(false);           // Elimina el requadre de focus (més net)
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        // Vora composta: línia exterior + padding interior
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color.darker(), 1, true), // Línia d'1px, lleugerament més fosca
                BorderFactory.createEmptyBorder(5, 14, 5, 14)));         // Padding: 5px dalt/baix, 14px esquerra/dreta
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); // Cursor de maneta en passar per sobre
    }

    // =========================================================================
    // MÈTODE: analitzarFitxer
    // S'executa quan l'usuari clica el botó "Analitzar"
    // 1. Valida que hi hagi un camí escrit i que el fitxer existeixi
    // 2. Llegeix el fitxer línia per línia
    // 3. Crida esSegura() per classificar cada contrasenya
    // 4. Mostra els resultats a les àrees de text
    // =========================================================================
    private void analitzarFitxer() {

        // getText() → obté el text del camp | trim() → elimina espais en blanc al voltant
        String cami = txtFitxerOrigen.getText().trim();

        // Validació: el camp no pot estar buit
        if (cami.isEmpty()) {
            // showMessageDialog(pare, missatge, títol, tipus d'icona)
            JOptionPane.showMessageDialog(this,
                    "Cal indicar el camí del fitxer d'origen.",
                    "Camí buit", JOptionPane.WARNING_MESSAGE); // Icona de advertència groga
            return; // Sortim del mètode, no fem res més
        }

        // Creem un objecte File per comprovar si el fitxer existeix al disc
        File fitxer = new File(cami);
        if (!fitxer.exists() || !fitxer.isFile()) { // exists()=existeix, isFile()=és un fitxer (no carpeta)
            JOptionPane.showMessageDialog(this,
                    "El fitxer no existeix:\n" + cami,
                    "Error de fitxer", JOptionPane.ERROR_MESSAGE); // Icona d'error vermella
            return;
        }

        // *** Imprimir per consola la ubicació del fitxer ***
        System.out.println("=== Analitzant fitxer ===");
        System.out.println("Ruta absoluta: " + fitxer.getAbsolutePath()); // Camí complet des de l'arrel
        System.out.println("Nom del fitxer: " + fitxer.getName());        // Només el nom (ex: contra.txt)
        System.out.println("Directori pare: " + fitxer.getParent());      // Carpeta on està el fitxer
        System.out.println("=========================");

        // Buidem les llistes i les àrees per si l'usuari torna a analitzar un altre fitxer
        llistaSegures.clear();
        llistaNoSegures.clear();
        areaSegures.setText("");    // Esborra el contingut de l'àrea de text
        areaNoSegures.setText("");

        // -----------------------------------------------------------------
        // LECTURA DEL FITXER
        // try-with-resources: el "try(...)" tanca automàticament el BufferedReader
        // en acabar, fins i tot si hi ha un error (IOException)
        // -----------------------------------------------------------------
        try (BufferedReader br = new BufferedReader(new FileReader(fitxer))) {
            String linia;
            // readLine() llegeix una línia cada vegada; retorna null en arribar al final
            while ((linia = br.readLine()) != null) {
                String contrasenya = linia.trim(); // Eliminem espais sobrants
                if (contrasenya.isEmpty()) {
                    continue; // Saltem línies buides (continue → va a la següent iteració del while)
                }

                // Classifiquem la contrasenya cridant al mètode esSegura()
                if (esSegura(contrasenya)) {
                    llistaSegures.add(contrasenya);          // Guardem a la llista
                    areaSegures.append(contrasenya + "\n");  // Mostrem a l'àrea (append = afegir al final)
                } else {
                    llistaNoSegures.add(contrasenya);
                    areaNoSegures.append(contrasenya + "\n");
                }
            }
        } catch (IOException ex) {
            // Si hi ha un error llegint (disc ple, permisos, etc.) mostrem l'error
            JOptionPane.showMessageDialog(this,
                    "Error en llegir el fitxer:\n" + ex.getMessage(),
                    "Error d'E/S", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Ara que ja tenim resultats, activem el botó Desar
        btnDesar.setEnabled(true);

        // Mostrem un resum dels resultats en un diàleg informatiu
        JOptionPane.showMessageDialog(this,
                "Anàlisi completada.\n"
                + "Segures: " + llistaSegures.size() + "\n"
                + "No segures: " + llistaNoSegures.size(),
                "Resultat", JOptionPane.INFORMATION_MESSAGE); // Icona d'informació blava
    }

    // =========================================================================
    // MÈTODE: esSegura
    // Rep una contrasenya (String) i retorna true o false
    // Una contrasenya és SEGURA si compleix els 3 requisits simultàniament:
    //   1. Longitud >= 8 caràcters
    //   2. Conté almenys un dígit (0-9)
    //   3. Conté almenys una lletra majúscula (A-Z)
    // =========================================================================
    // Fitxer de prova: C:\Users\kafae\Documents\contra.txt
    private boolean esSegura(String contrasenya) {

        // Requisit 1: si té menys de 8 caràcters, ja no cal mirar res més
        if (contrasenya.length() < 8) {
            return false; // Retornem false directament
        }

        // Variables bandera: comencen a false, es posen a true si trobem el caràcter
        boolean teNumero = false;
        boolean teMajuscula = false;

        // toCharArray() converteix el String en un array de char: "Hola1" → ['H','o','l','a','1']
        for (char c : contrasenya.toCharArray()) {
            if (Character.isDigit(c)) {
                teNumero = true; // isDigit: comprova si és 0-9

                        }if (Character.isUpperCase(c)) {
                teMajuscula = true; // isUpperCase: comprova si és A-Z
            }
            // Optimització: si ja hem trobat les dues coses, no cal continuar el bucle
            if (teNumero && teMajuscula) {
                break; // break → surt del bucle for immediatament
            }
        }

        // Retorna true NOMÉS si les dues condicions s'han complert
        return teNumero && teMajuscula;
    }

    // =========================================================================
    // MÈTODE: desarFitxer
    // S'executa quan l'usuari clica el botó "Desar"
    // Escriu totes les contrasenyes de llistaSegures al fitxer de destí
    // =========================================================================
    private void desarFitxer() {
        String cami = txtFitxerDesti.getText().trim();

        // Validació: el camp de destí no pot estar buit
        if (cami.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Cal indicar el camí del fitxer de destí.",
                    "Camí buit", JOptionPane.WARNING_MESSAGE);
            return;
        }

        File fitxer = new File(cami);

        // Si el fitxer ja existeix al disc, preguntem si el vol sobreescriure
        if (fitxer.exists()) {
            // showConfirmDialog retorna un int: YES_OPTION, NO_OPTION o CANCEL_OPTION
            int opcio = JOptionPane.showConfirmDialog(this,
                    "El fitxer ja existeix. Voleu sobreescriure'l?",
                    "Fitxer existent", JOptionPane.YES_NO_OPTION);
            if (opcio != JOptionPane.YES_OPTION) {
                return; // L'usuari va dir NO → sortim sense desar
            }
        }

        // -----------------------------------------------------------------
        // ESCRIPTURA AL FITXER
        // PrintWriter facilita escriure text amb println (afegeix \n automàticament)
        // try-with-resources tanca el fitxer automàticament en acabar
        // -----------------------------------------------------------------
        try (PrintWriter pw = new PrintWriter(new FileWriter(fitxer))) {
            for (String c : llistaSegures) {
                pw.println(c); // Escriu la contrasenya i salta de línia
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error en desar el fitxer:\n" + ex.getMessage(),
                    "Error d'E/S", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // *** Imprimir per consola on s'ha desat el fitxer resultant ***
        System.out.println("=== Fitxer desat ===");
        System.out.println("Ruta absoluta: " + fitxer.getAbsolutePath());
        System.out.println("Contrasenyes segures desades: " + llistaSegures.size());
        System.out.println("====================");

        // Confirmació a l'usuari
        JOptionPane.showMessageDialog(this,
                "Fitxer desat correctament.\n"
                + llistaSegures.size() + " contrasenya(es) segura(es) guardada(es).",
                "Èxit", JOptionPane.INFORMATION_MESSAGE);
    }

    // =========================================================================
    // MAIN: punt d'entrada del programa (s'executa primer de tot)
    // =========================================================================
    public static void main(String[] args) {

        // Intentem posar el look & feel natiu del sistema operatiu
        // Fa que els botons i camps semblin de Windows/Mac/Linux en comptes de Java genèric
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Si falla (ex: en alguns servidors sense pantalla), simplement continuem
        }

        // SwingUtilities.invokeLater: garanteix que la finestra es crea al thread
        // correcte de Swing (EDT - Event Dispatch Thread).
        // NORMA D'OR de Swing: mai crear ni modificar components fora del EDT.
        SwingUtilities.invokeLater(() -> new PasswordFilter().setVisible(true));
        //                                                      ^ fa la finestra visible
    }
}
