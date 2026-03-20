package es.cide.programacion;

import java.io.File;
import java.util.Scanner;

public class CreadorCarpetas {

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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ruta = sc.nextLine();
        File file = new File(ruta);
        try {
            Crear(file);
            if (Crear(file)) {
                ruta = file.getPath();
                File file2 = new File(ruta, "hola.txt");
                try {
                    file2.createNewFile();
                } catch (Exception e) {
                    System.out.println("Error al crear el archivo");
                }
            }
            System.out.println("Creada");
        } catch (Exception e) {
            System.out.println("No fue creado");
            e.printStackTrace();
        }
        sc.close();
    }
}
