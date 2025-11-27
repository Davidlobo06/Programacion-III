package semana9.controlador;

import semana9.modelo.*;
import semana9.vista.VistaLibros;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class ControladorLibros {
    private ModeloLibros modelo;
    private VistaLibros vista;
    
    // Rutas al Escritorio
    private final String DESKTOP = System.getProperty("user.home") + File.separator + "Desktop" + File.separator;
    private final String FILE_BIN = DESKTOP + "libros.bin";
    private final String FILE_CSV = DESKTOP + "libros.csv";
    private final String FILE_JSON = DESKTOP + "libros.json";
    private final String FILE_XML = DESKTOP + "libros.xml";

    public ControladorLibros(ModeloLibros m, VistaLibros v) {
        this.modelo = m;
        this.vista = v;
    }

    public void iniciar() {
        // 1. Carga inicial (Ejercicio 1: Comprobar si existe binario)
        if (Files.exists(Paths.get(FILE_BIN))) {
            try {
                ArrayList<Libro> cargados = Persistencia.cargarBinario(FILE_BIN);
                modelo.setLista(cargados);
                vista.mostrarMensaje("Datos cargados de " + FILE_BIN);
            } catch (Exception e) {
                vista.mostrarMensaje("Error cargando datos: " + e.getMessage());
            }
        } else {
            vista.mostrarMensaje("No se encontró fichero de datos previo.");
        }

        // 2. Bucle del Menú
        boolean salir = false;
        while (!salir) {
            try {
                switch (vista.mostrarMenu()) {
                    case 1: vista.mostrarLista(modelo.getLista()); break;
                    case 2: modelo.agregar(vista.pedirDatosLibro()); break;
                    case 3: 
                        String isbnBorrar = vista.pedirString("ISBN a borrar: ");
                        if(modelo.eliminar(isbnBorrar)) vista.mostrarMensaje("Eliminado.");
                        else vista.mostrarMensaje("No encontrado.");
                        break;
                    case 4:
                        // Modificar (Simplificado: borrar y crear nuevo)
                        String isbnMod = vista.pedirString("ISBN a modificar: ");
                        if (modelo.buscar(isbnMod) != null) {
                            modelo.eliminar(isbnMod);
                            vista.mostrarMensaje("Introduce nuevos datos:");
                            modelo.agregar(vista.pedirDatosLibro());
                        } else vista.mostrarMensaje("No existe.");
                        break;
                    
                    // EXPORTACIONES
                    case 5: Persistencia.exportarCSV(modelo.getLista(), FILE_CSV); vista.mostrarMensaje("CSV guardado."); break;
                    case 6: Persistencia.exportarJSON(modelo.getLista(), FILE_JSON); vista.mostrarMensaje("JSON guardado."); break;
                    case 7: Persistencia.exportarXML(modelo.getLista(), FILE_XML); vista.mostrarMensaje("XML guardado."); break;

                    // IMPORTACIONES (Con lógica de no duplicados)
                    case 8: fusionarListas(Persistencia.importarJSON(FILE_JSON)); break;
                    case 9: fusionarListas(Persistencia.importarXML(FILE_XML)); break;
                    case 10: fusionarListas(Persistencia.importarCSV(FILE_CSV)); break;

                    case 11:
                        // Guardado automático al salir
                        Persistencia.guardarBinario(modelo.getLista(), FILE_BIN);
                        vista.mostrarMensaje("Datos guardados en " + FILE_BIN);
                        salir = true;
                        break;
                    default: vista.mostrarMensaje("Opción incorrecta.");
                }
            } catch (Exception e) {
                vista.mostrarMensaje("ERROR: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    // Método auxiliar para "Importar evitando duplicados"
    private void fusionarListas(ArrayList<Libro> nuevos) {
        int cont = 0;
        for (Libro l : nuevos) {
            if (modelo.buscar(l.getIsbn()) == null) {
                modelo.agregar(l);
                cont++;
            }
        }
        vista.mostrarMensaje("Importados " + cont + " libros nuevos.");
    }
}