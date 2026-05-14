package a07;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class A07 {

    public static void main(String[] args) {
        try (BufferedWriter out = new BufferedWriter(new FileWriter("quijote_TCR.txt")))
        {
            String cadena = "En un lugar de la mancha,";
            for (int i = 0; i < cadena.length(); i++) {
                out.write(cadena.charAt(i));
            }
            
            cadena = "de cuyo nombre no quiero acordarme.";
            out.newLine();
            out.write(cadena);
            
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

}