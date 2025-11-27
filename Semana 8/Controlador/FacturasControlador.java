package controlador;
import modelo.GestorFacturas;
import vista.FacturaVista;

public class FacturaControlador {
    private GestorFacturas modelo;
    private FacturaVista vista;

    public FacturaControlador(GestorFacturas m, FacturaVista v) { this.modelo = m; this.vista = v; }

    public void iniciar() {
        boolean seguir = true;
        while (seguir) {
            try {
                switch (vista.mostrarMenu()) {
                    case 1:
                        String ruta = vista.pedirRuta();
                        modelo.leerTSV(ruta);
                        vista.mostrarMensaje("Facturas cargadas: " + modelo.getFacturas().size());
                        break;
                    case 2:
                        double min = vista.pedirCantidad();
                        vista.mostrarLista(modelo.filtrarPorImporteMinimo(min));
                        break;
                    case 3:
                        modelo.exportarHTML("facturas.html");
                        vista.mostrarMensaje("Exportado a facturas.html");
                        break;
                    case 4:
                        modelo.exportarCSV("facturas.csv");
                        vista.mostrarMensaje("Exportado a facturas.csv");
                        break;
                    case 5: seguir = false; break;
                }
            } catch (Exception e) {
                vista.mostrarMensaje("Error: " + e.getMessage());
            }
        }
    }
}