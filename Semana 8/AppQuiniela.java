import modelo.QuinielaModelo;
import vista.QuinielaVista;
import controlador.QuinielaControlador;

public class AppQuiniela {
    public static void main(String[] args) {
        new QuinielaControlador(new QuinielaModelo(), new QuinielaVista()).iniciar();
    }
}