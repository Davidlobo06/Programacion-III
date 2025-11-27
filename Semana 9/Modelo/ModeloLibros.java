package semana9.modelo;

import java.util.ArrayList;
import java.util.List;

public class ModeloLibros {
    private ArrayList<Libro> listaLibros;

    public ModeloLibros() {
        this.listaLibros = new ArrayList<>();
    }

    public void setLista(ArrayList<Libro> lista) { this.listaLibros = lista; }
    public ArrayList<Libro> getLista() { return listaLibros; }

    // CRUD Básico
    public void agregar(Libro l) {
        if (!listaLibros.contains(l)) {
            listaLibros.add(l);
        }
    }

    public boolean eliminar(String isbn) {
        return listaLibros.removeIf(l -> l.getIsbn().equalsIgnoreCase(isbn));
    }

    public Libro buscar(String isbn) {
        for (Libro l : listaLibros) {
            if (l.getIsbn().equalsIgnoreCase(isbn)) return l;
        }
        return null;
    }
}