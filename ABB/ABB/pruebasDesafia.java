package ABB;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class pruebasDesafia {
    public static void main(String[] args) {
        ABBPalabras indice = new ABBPalabras();

        try {
            File archivo = new File("Texto.txt");
            Scanner lector = new Scanner(archivo);
            while (lector.hasNext()) {
                String palabra = lector.next();

                palabra = palabra.replaceAll("[^a-zA-ZáéíóúÁÉÍÓÚñÑ]", "");
                if (!palabra.isEmpty()) {
                    indice.agregar(palabra);
                }
            }          
            lector.close();
            System.out.println("--- ÍNDICE DE PALABRAS (Texto.txt) ---");
            indice.mostrarIndice();
        } catch (FileNotFoundException e) {
            System.out.println("Error: VSCode no encuentra el archivo 'Texto.txt'.");
            System.out.println("CWD actual: " + System.getProperty("user.dir"));
        }
    }
}