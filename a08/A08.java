/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a08;

import java.io.*;
import java.util.Scanner;

public class A08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Introduce el nombre del fichero a duplicar: ");
        String nombreOriginal = sc.nextLine();
        String nombreCopia = "copia_de_" + nombreOriginal;
        
        try (BufferedReader in = new BufferedReader(new FileReader(nombreOriginal));
             BufferedWriter out = new BufferedWriter(new FileWriter(nombreCopia))) {
            
            String linea = in.readLine();
            while (linea != null) {
                out.write(linea);
                out.newLine();
                linea = in.readLine();
            }
            
            System.out.println("Fichero duplicado con éxito como: " + nombreCopia);
            
        } catch (IOException e) {
            System.out.println("Error durante la duplicación: " + e.getMessage());
        }
    }
}
