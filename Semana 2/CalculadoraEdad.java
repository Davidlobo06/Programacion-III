import java.util.Scanner;

public class CalculadoraEdad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce tu año de nacimiento: ");
        int nacimiento = sc.nextInt();

        System.out.print("Introduce el año actual: ");
        int actual = sc.nextInt();

        int edad = actual - nacimiento;

        System.out.printf("Si naciste en %d y estamos en %d, tienes %d años.%n", nacimiento, actual, edad);

        sc.close();
    }
}