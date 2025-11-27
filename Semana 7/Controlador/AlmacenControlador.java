package controlador;
import modelo.AlmacenModelo;
import vista.AlmacenVista;

public class AlmacenControlador {
    private AlmacenModelo modelo;
    private AlmacenVista vista;

    public AlmacenControlador(AlmacenModelo m, AlmacenVista v) { this.modelo = m; this.vista = v; }

    public void iniciar() {
        while (true) {
            vista.mostrarMsg("1. Ventas | 2. Precios | 3. Calc | 4. Mostrar | q. Salir");
            String op = new java.util.Scanner(System.in).nextLine();
            if (op.equals("q")) break;

            if (op.equals("1")) {
                for (int i = 0; i < 5; i++) {
                    modelo.setVenta(i, 0, vista.pedirInt("Almacen " + i + " Prod 1: "));
                    modelo.setVenta(i, 1, vista.pedirInt("Almacen " + i + " Prod 2: "));
                }
            } else if (op.equals("2")) {
                modelo.setPrecio(0, vista.pedirDouble("Precio Prod 1: "));
                modelo.setPrecio(1, vista.pedirDouble("Precio Prod 2: "));
            } else if (op.equals("3")) {
                vista.mostrarMsg("Calculando...");
            } else if (op.equals("4")) {
                vista.mostrarMsg("Total: " + modelo.calcularIngresosTotales());
            }
        }
    }
}