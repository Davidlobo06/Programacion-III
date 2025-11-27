package controlador;
import modelo.SumaModelo;
import vista.SumaVista;

public class SumaControlador {
    private SumaModelo modelo;
    private SumaVista vista;
    private int n1, n2, suma;

    public SumaControlador(SumaModelo m, SumaVista v) {
        this.modelo = m; this.vista = v;
    }

    public void iniciar() {
        boolean seguir = true;
        while (seguir) {
            try {
                int op = vista.mostrarMenu();
                switch (op) {
                    case 1:
                        n1 = vista.pedirEntero("Num 1: ");
                        n2 = vista.pedirEntero("Num 2: ");
                        break;
                    case 2:
                        suma = modelo.sumar(n1, n2);
                        System.out.println("Suma calculada internamente.");
                        break;
                    case 3:
                        vista.mostrarResultado(suma);
                        break;
                    case 0: seguir = false; break;
                }
            } catch (Exception e) { System.out.println("Error entrada."); }
        }
    }
}