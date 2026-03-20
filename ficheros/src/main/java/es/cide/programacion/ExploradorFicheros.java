package es.cide.programacion;

import java.io.File;
import java.util.Scanner;

public class ExploradorFicheros {

    public static void ListarFiles(final File folder) {
        for (final File fileEntry : folder.listFiles()) {
            System.out.println(fileEntry.getName());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ruta = sc.nextLine();
        File file = new File(ruta);
        try {
            ListarFiles(file);
        } catch (Exception e) {
            System.out.println("Ruta incorrecta");
            e.printStackTrace();
        }
        sc.close();
    }
}
