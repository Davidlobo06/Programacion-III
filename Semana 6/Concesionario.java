import java.util.ArrayList;
import java.util.Scanner;

public class Concesionario {
    static ArrayList<Coche> stock = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n--- CONCESIONARIO ---");
            System.out.println("1. Añadir Coche");
            System.out.println("2. Listar Coches");
            System.out.println("3. Eliminar Coche");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    System.out.print("Matrícula: ");
                    String mat = sc.nextLine();
                    System.out.print("Modelo: ");
                    String mod = sc.nextLine();
                    System.out.print("Precio: ");
                    double pre = Double.parseDouble(sc.nextLine());
                    stock.add(new Coche(mat, mod, pre));
                    break;
                case 2:
                    if (stock.isEmpty()) System.out.println("No hay coches.");
                    else for (Coche c : stock) System.out.println(c);
                    break;
                case 3:
                    System.out.print("Matrícula a borrar: ");
                    String matBorrar = sc.nextLine();
                    stock.removeIf(c -> c.getMatricula().equalsIgnoreCase(matBorrar));
                    System.out.println("Operación realizada.");
                    break;
            }
        } while (opcion != 4);
    }
}