/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.misnotas;

/**
 *
 * @Joel Reinoso
 */

import java.io.*;

public class MisNotas {

    public static void main(String[] args) {
        
        //definicion de variable de texto y nombre del archivo que se genera 
        String nombreArchivo = "mis_notas.txt";

        // bloque de escritura del arhivo de texto
        try {
            // operacion FileWriter permite escribir en el archivo
            FileWriter fw = new FileWriter(nombreArchivo);
            // operacion PrintWriter ayuda a la impresion en el archivo gracias println()
            PrintWriter pw = new PrintWriter(fw);

            // notas personales linea a linea
            pw.println("La clase de esta semana es sobre colecciones y archivos");
            pw.println("La clase es complicada para entenderla hay que practicar y revisar el material");
            pw.println("Para que se actualice el archivo debemos cerrarlo cada vez que corramos el programa");

            // cerrando las operaciones PrintWriter y FileWriter
            pw.close();
            fw.close();
            //impresion de mensaje al realiazrce la escritura correctamente concatenacion del archivo
            System.out.println(" Escritura completada en " + nombreArchivo);
         
        // catch clase para capturar problemas durante la escritura del archivo de texto
        } catch (IOException e) {
            System.out.println(" Error al escribir en el archivo: " + e.getMessage());
        }

        // bloque de lectura del archivo de texto
        try {
            // operacion BufferedReader permite leer linea por linea
            BufferedReader br = new BufferedReader(new FileReader(nombreArchivo));
            String linea;

            // bucle para leer cada linea con readLine()
            while ((linea = br.readLine()) != null) {
                // Impresion de cada linea precedido de la palabra Nota:
                System.out.println("Nota: " + linea);
            }

            // cerrando la operacion BufferedReader
            br.close();
        
        // catch para la captura de errores en la lectura del archivo de texto
        } catch (IOException e) {
            System.out.println(" Error al leer el archivo: " + e.getMessage());
        }
    }
}

