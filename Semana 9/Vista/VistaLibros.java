package semana9.vista;

import java.util.List;
import java.util.Scanner;
import semana9.modelo.Libro;

public class VistaLibros {
    private Scanner sc = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("\n--- GESTOR DE LIBROS 3000 ---");
        System.out.println("1. Listar Libros");
        System.out.println("2. Añadir Libro");
        System.out.println("3. Eliminar Libro");
        System.out.println("4. Modificar Libro");
        System.out.println("5. Exportar CSV");
        System.out.println("6. Exportar JSON");
        System.out.println("7. Exportar XML");
        System.out.println("8. Importar JSON");
        System.out.println("9. Importar XML");
        System.out.println("10. Importar CSV");
        System.out.println("11. Salir (Guardar y Cerrar)");
        System.out.print("Elige una opción: ");
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (Exception e) { return -1; }
    }

    public void mostrarMensaje(String msg) { System.out.println(">> " + msg); }

    public void mostrarLista(List<Libro> lista) {
        System.out.println("\n------------------------------------------------------------");
        System.out.printf("| %-13s | %-20s | %-15s | %4s |%n", "ISBN", "TITULO", "AUTOR", "AÑO");
        System.out.println("------------------------------------------------------------");
        for (Libro l : lista) System.out.println(l);
        System.out.println("------------------------------------------------------------");
    }

    public Libro pedirDatosLibro() {
        System.out.print("ISBN: "); String isbn = sc.nextLine();
        System.out.print("Título: "); String titulo = sc.nextLine();
        System.out.print("Autor: "); String autor = sc.nextLine();
        System.out.print("Año: "); int anio = Integer.parseInt(sc.nextLine());
        return new Libro(isbn, titulo, autor, anio);
    }

    public String pedirString(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }
}