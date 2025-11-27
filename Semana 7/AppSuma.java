import modelo.SumaModelo;
import vista.SumaVista;
import controlador.SumaControlador;

public class AppSuma {
    public static void main(String[] args) {
        new SumaControlador(new SumaModelo(), new SumaVista()).iniciar();
    }
}