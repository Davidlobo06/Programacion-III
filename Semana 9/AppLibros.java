import semana9.modelo.ModeloLibros;
import semana9.vista.VistaLibros;
import semana9.controlador.ControladorLibros;

public class AppLibros {
    public static void main(String[] args) {
        new ControladorLibros(new ModeloLibros(), new VistaLibros()).iniciar();
    }
}