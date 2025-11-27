package controlador;
import modelo.QuinielaModelo;
import modelo.Partido;
import vista.QuinielaVista;

public class QuinielaControlador {
    private QuinielaModelo modelo;
    private QuinielaVista vista;

    public QuinielaControlador(QuinielaModelo m, QuinielaVista v) { this.modelo = m; this.vista = v; }

    public void iniciar() {
        try {
            vista.mostrarMensaje("Cargando partidos...");
            modelo.cargarPartidosDesdeFichero();
            
            for (Partido p : modelo.getPartidos()) {
                String res = vista.pedirResultado(p.getLocal(), p.getVisitante());
                p.setResultado(res);
            }
            
            vista.mostrarQuiniela(modelo.getPartidos());

        } catch (Exception e) {
            vista.mostrarMensaje("Error: " + e.getMessage());
        }
    }
}