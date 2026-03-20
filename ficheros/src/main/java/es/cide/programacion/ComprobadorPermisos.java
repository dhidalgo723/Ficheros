package es.cide.programacion;

import java.io.File;
import java.io.FileInputStream;
import java.util.Scanner;

public class ComprobadorPermisos {

    public static Scanner sc = new Scanner(System.in);
    public static String ruta = ".";
    public static File file = new File(ruta, "datos.txt");
    public static FileInputStream filein;

    public static void Read(File folder) {
        if (folder.canRead()) {
            System.out.println("Tiene permisos de leer");
        } else {
            System.out.println("No tienes permisos de leer");
        }
    }

    public static void Write(File folder) {
        if (folder.canWrite()) {
            System.out.println("Tiene permisos de escritura");
        } else {
            System.out.println("No tienes permisos de escritura");
        }
    }

    public static void Execution(File folder) {
        if (folder.canExecute()) {
            System.out.println("Tiene permisos de ejecución");
        } else {
            System.out.println("No tienes permisos de ejecución");
        }
    }

    public static boolean IsFile(File folder) {
        if (folder.isFile()) {
            System.out.println("Es un archivo");
            return true;
        } else {
            System.out.println("No es un archivo");
            return false;
        }
    }

    public static boolean IsFolder(File folder) {
        if (folder.isDirectory()) {
            System.out.println("Es una carpeta");
            return true;
        } else {
            System.out.println("No es una carpeta");
            return false;
        }
    }

    public static String AbsolutePath(File folder) {
        return folder.getAbsolutePath();
    }

}
