/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.trabajoarchivostexto;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TrabajoArchivosTexto {

    public static void main(String[] args) {
        // Nombre del archivo
        String nombreArchivo = "mis_notas.txt";

        // -------------------------------
        // ESCRITURA EN EL ARCHIVO DE TEXTO
        // -------------------------------
        try {
            // FileWriter: permite escribir en un archivo
            // PrintWriter: facilita escribir líneas de texto
            FileWriter fw = new FileWriter(nombreArchivo);
            PrintWriter pw = new PrintWriter(fw);

            // Escribimos tres notas personales
            pw.println("Hoy aprendí a manejar archivos en Java.");
            pw.println("Es importante cerrar los recursos después de usarlos.");
            pw.println("La práctica constante mejora mis habilidades de programación.");

            // Cerramos el escritor
            pw.close();
            fw.close();

            System.out.println("Notas escritas correctamente en " + nombreArchivo);

        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
        }

        // -------------------------------
        // LECTURA DEL ARCHIVO DE TEXTO
        // -------------------------------
        try {
            // BufferedReader: permite leer texto de un archivo línea por línea
            BufferedReader br = new BufferedReader(new FileReader(nombreArchivo));
            String linea;

            System.out.println("\nContenido del archivo:");

            // Leemos cada línea hasta que sea null (fin del archivo)
            while ((linea = br.readLine()) != null) {
                System.out.println("Nota: " + linea);
            }

            // Cerramos el lector
            br.close();

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}

