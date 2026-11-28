package Datos;

import java.io.FileWriter;
import java.io.IOException;

public class dArchivoBoletin {

    public boolean exportarTexto(String nombreArchivo, String contenido) {
        try (FileWriter writer = new FileWriter(nombreArchivo)) {
            writer.write(contenido);
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}