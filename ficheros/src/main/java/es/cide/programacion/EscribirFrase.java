package es.cide.programacion;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class EscribirFrase {

    public static Scanner sc = new Scanner(System.in);
    public static String ruta = ".";
    public static File file = new File(ruta, "datos.txt");
    public static FileOutputStream fileout;

    public static boolean Crear(final File folder) {
        if (!folder.exists()) {
            folder.mkdirs();
        }
        try {
            folder.createNewFile();
        } catch (Exception e) {
            System.out.println("Error");
        }
        return folder.exists();
    }

    public static void EscribirCaracter() throws IOException {
        char caracter;
        String text = "Hola, estic aprenent Java!";
        try {
            fileout = new FileOutputStream("datos.txt");
            for (int i = 0; i < text.length(); i++) {
                caracter = text.charAt(i);
                fileout.write((byte) caracter);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally { // para el finally hay que hacer el throws IOException
            fileout.close();
        }
    }

    public static void main(String[] args) throws IOException {
        Crear(file);
        EscribirCaracter();
    }

}
