package es.cide.programacion;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ReadAndWrite {

    public static void escribirArxiu() throws IOException {
        FileOutputStream file = null;
        char caracter;
        String text = "En una galaaxia muy muy lejana...";
        try {
            file = new FileOutputStream("datos.txt");
            for (int i = 0; i < text.length(); i++) {
                caracter = text.charAt(i);
                file.write((byte) caracter);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            file.close();
        }
    }

    public static void llegirArxiu() throws IOException {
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
        } catch (Exception e) {
        }
    }

}
