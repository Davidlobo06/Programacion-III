package vista;
import java.util.List;
import java.util.Scanner;
import modelo.Factura;

public class FacturaVista {
    Scanner sc = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("\n1. Cargar TSV | 2. Filtrar | 3. Exportar HTML | 4. Exportar CSV | 5. Salir");
        System.out.print("Opción: ");
        return Integer.parseInt(sc.nextLine());
    }

    public String pedirRuta() {
        System.out.print("Introduce la ruta del fichero: ");
        return sc.nextLine();
    }

    public double pedirCantidad() {
        System.out.print("Introduce cantidad mínima: ");
        return Double.parseDouble(sc.nextLine());
    }

    public void mostrarLista(List<Factura> lista) {
        for (Factura f : lista) System.out.println(f);
    }

    public void mostrarMensaje(String m) { System.out.println(m); }
}