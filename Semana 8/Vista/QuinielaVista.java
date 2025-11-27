package vista;
import java.util.Scanner;
import modelo.Partido;
import java.util.List;

public class QuinielaVista {
    Scanner sc = new Scanner(System.in);

    public void mostrarMensaje(String s) { System.out.println(s); }
    
    public String pedirResultado(String local, String visitante) {
        System.out.print("Resultado para " + local + " vs " + visitante + " (1/X/2): ");
        return sc.nextLine().toUpperCase();
    }

    public void mostrarQuiniela(List<Partido> partidos) {
        System.out.println("\n--- QUINIELA ---");
        for (int i = 0; i < partidos.size(); i++) {
            System.out.printf("%2d. %s%n", (i + 1), partidos.get(i));
        }
    }
}