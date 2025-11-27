import java.util.Scanner;

public class SumaNumeros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- SUMA DE DOS NÚMEROS ---");
        System.out.print("Introduce el primer número: ");
        int numero1 = scanner.nextInt(); 

        System.out.print("Introduce el segundo número: ");
        int numero2 = scanner.nextInt();

        int resultado = numero1 + numero2;

        System.out.println("El resultado de la suma es: " + resultado);
        scanner.close();
    }
}