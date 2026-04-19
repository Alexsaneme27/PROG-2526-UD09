package a04;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;

public class A04 {
    public static void main(String[] args) {
        String nombreFichero = "NumerosReales.txt";
        BufferedReader in = null;
        
        double suma = 0;
        int contador = 0;

        try {
            // Abrimos el flujo de lectura (página 44 del PDF)
            in = new BufferedReader(new FileReader(nombreFichero));
            String linea = in.readLine();

            if (linea != null) {
                // Separamos los números por espacios (página 45 del PDF)
                String[] partes = linea.split(" ");

                for (String parte : partes) {
                    // Convertimos cada parte a double
                    // Usamos el punto como separador decimal si es necesario
                    double numero = Double.parseDouble(parte);
                    suma += numero;
                    contador++;
                }
            }

            // Mostramos resultados
            if (contador > 0) {
                double media = suma / contador;
                System.out.println("Suma total: " + suma);
                System.out.println("Media aritmética: " + media);
            } else {
                System.out.println("El archivo está vacío.");
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error de formato: Asegúrate de que el archivo solo contenga números.");
        } finally {
            // Cerramos el flujo siempre (página 45 del PDF)
            try {
                if (in != null) {
                    in.close();
                }
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }
}
