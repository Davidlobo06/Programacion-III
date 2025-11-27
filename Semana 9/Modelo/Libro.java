package semana9.modelo;

import java.io.Serializable;
import java.util.Objects;

// Serializable es OBLIGATORIO para guardar en .bin
public class Libro implements Serializable {
    private static final long serialVersionUID = 1L; 

    private String isbn;
    private String titulo;
    private String autor;
    private int anio;

    // Constructor vacío (Necesario para JSON/XML)
    public Libro() {}

    public Libro(String isbn, String titulo, String autor, int anio) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
    }

    // Getters y Setters
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    @Override
    public String toString() {
        return String.format("| %-13s | %-20s | %-15s | %4d |", isbn, titulo, autor, anio);
    }

    // Vital para evitar duplicados en las colecciones
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Libro libro = (Libro) o;
        return Objects.equals(isbn, libro.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
}