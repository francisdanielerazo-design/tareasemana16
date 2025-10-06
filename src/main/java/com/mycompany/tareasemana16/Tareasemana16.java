/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tareasemana16;

/**
 *
 * @author Hp
 */
import java.io.*;
public class Tareasemana16 {
 private static final String m= "mis_notas.txt.";

    public static void main(String[] args) {
    try 
        
        
        (PrintWriter pw = new PrintWriter(new FileWriter(m))) {
            System.out.println("-> Escribiendo notas...");
            
            pw.println("Reflexion: La practica diaria es fundamental para dominar Java.");
            pw.println("Idea: Deberia crear un proyecto de gestion de tareas la proxima semana.");
            pw.println("Aprendizaje: La informatica es fundamental para el desarrollo del pais");
            
            System.out.println("-> Escritura completada.\n");
        } catch (IOException e) {
            System.err.println("Error de escritura: " + e.getMessage());
        }

        // --- 2. Lectura de Archivo de Texto ---
        // Usa try-with-resources para asegurar el cierre de FileReader y BufferedReader.
        try (BufferedReader lector = new BufferedReader(new FileReader(m))) {
            System.out.println("-> Leyendo notas:");
            String linea;

            // Lee línea por línea hasta que readLine() devuelve null (fin del archivo)
            while ((linea = lector.readLine()) != null) {
                // Muestra la línea leída precedida por "Nota:"
                System.out.println("m: " + linea);
            }
            
            System.out.println("\n-> Lectura completada.");
        } catch (IOException e) {
            System.err.println("Error de lectura: " + e.getMessage());
 }

}
}

   
