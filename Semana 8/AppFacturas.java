import modelo.GestorFacturas;
import vista.FacturaVista;
import controlador.FacturaControlador;

public class AppFacturas {
    public static void main(String[] args) {
        new FacturaControlador(new GestorFacturas(), new FacturaVista()).iniciar();
    }
}