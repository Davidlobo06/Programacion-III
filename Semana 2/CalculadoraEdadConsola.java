import java.io.Console;

public class CalculadoraEdadConsola {
    public static void main(String[] args) {
        Console c = System.console();

        if (c == null) {
            System.err.println("Error: No hay consola disponible.");
            System.err.println("NOTA: Este programa debe ejecutarse desde la terminal (CMD), no desde el IDE.");
            return;
        }

        String strNacimiento = c.readLine("Introduce tu año de nacimiento: ");
        String strActual = c.readLine("Introduce el año actual: ");

        try {
            int nacimiento = Integer.parseInt(strNacimiento);
            int actual = Integer.parseInt(strActual);

            int edad = actual - nacimiento;

            c.printf("Edad calculada: %d años.%n", edad);

        } catch (NumberFormatException e) {
            System.err.println("Error: Por favor, introduce números válidos.");
        }
    }
}