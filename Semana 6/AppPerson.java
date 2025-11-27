import java.util.ArrayList;
import java.util.Scanner;

public class AppPersonas {
    static ArrayList<Person> personas = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int op;
        do {
            System.out.println("\n--- GESTIÓN PERSONAS ---");
            System.out.println("1. Alta | 2. Baja | 3. Listar | 4. Salir");
            op = Integer.parseInt(sc.nextLine());

            if (op == 1) {
                System.out.print("Nombre: ");
                String n = sc.nextLine();
                System.out.print("Altura (m): ");
                float h = Float.parseFloat(sc.nextLine());
                System.out.print("Peso (kg): ");
                float w = Float.parseFloat(sc.nextLine());
                personas.add(new Person(n, h, w));
            } else if (op == 2) {
                System.out.print("Nombre a borrar: ");
                String n = sc.nextLine();
                personas.removeIf(p -> p.getNombre().equalsIgnoreCase(n));
            } else if (op == 3) {
                for (Person p : personas) System.out.println(p);
            }
        } while (op != 4);
    }
}