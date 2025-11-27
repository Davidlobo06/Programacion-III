package vista;
import java.util.Scanner;

public class SumaVista {
    private Scanner sc = new Scanner(System.in);

    public int pedirEntero(String mensaje) {
        System.out.print(mensaje);
        return Integer.parseInt(sc.nextLine());
    }
    public void mostrarResultado(int res) {
        System.out.println("El resultado es: " + res);
    }
    public int mostrarMenu() {
        System.out.println("1. Leer | 2. Calcular | 3. Mostrar | q. Salir");
        String s = sc.nextLine();
        return s.equals("q") ? 0 : Integer.parseInt(s);
    }
}