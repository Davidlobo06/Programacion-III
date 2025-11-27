import com.coti.tools.Esdia; // Importamos la clase de la biblioteca

public class MediaAritmetica {
    public static void main(String[] args) {
        int n = 0;

        // 1. Pedir N (validando que sea > 0)
        do {
            // Esdia.readInt muestra el mensaje y lee el entero automáticamente
            n = Esdia.readInt("Introduce la cantidad de números a calcular (N > 0): ");
            
            if (n <= 0) {
                System.err.println("Error: El número debe ser mayor que cero. Inténtalo de nuevo.");
            }
        } while (n <= 0);

        // 2. Pedir los números y sumar
        float suma = 0;
        for (int i = 0; i < n; i++) {
            // Usamos readFloat para leer decimales
            float numero = Esdia.readFloat("Introduce el número " + (i + 1) + ": ");
            suma += numero;
        }

        // 3. Calcular y mostrar media
        float media = suma / n;
        System.out.printf("La media aritmética es: %.2f%n", media);
    }
}