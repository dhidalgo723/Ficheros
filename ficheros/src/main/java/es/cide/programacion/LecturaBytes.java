package es.cide.programacion;

import java.io.File;
import java.io.FileInputStream;
import java.util.Scanner;

public class LecturaBytes {

    public static Scanner sc = new Scanner(System.in);
    public static String ruta = ".";
    public static File file = new File(ruta, "datos.txt");
    public static FileInputStream filein;

    public static void LecturaBytes() {
        FileInputStream file = null;
        String text = "";
        char caracter;
        try {
            file = new FileInputStream("datos.txt");
            int size = file.available();
            for (int i = 0; i < size; i++) {
                caracter = (char) file.read();
                text = text + caracter;
            }
            System.out.println(text);
            System.out.println("Tamaño de bytes: " + size);
        } catch (Exception e) {
        }
    }
}
