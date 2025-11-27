package semana9.modelo;

import java.io.*;
import java.nio.file.*;
import java.util.*;
// IMPORTS PARA JSON/XML (Si no tienes las librerías, comenta estas líneas)
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.core.type.TypeReference;

public class Persistencia {
    
    // --- BINARIO (Serialización Nata de Java) ---
    public static void guardarBinario(List<Libro> lista, String ruta) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ruta))) {
            oos.writeObject(lista);
        }
    }

    @SuppressWarnings("unchecked")
    public static ArrayList<Libro> cargarBinario(String ruta) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ruta))) {
            return (ArrayList<Libro>) ois.readObject();
        }
    }

    // --- CSV (Texto delimitado) ---
    public static void exportarCSV(List<Libro> lista, String ruta) throws IOException {
        List<String> lineas = new ArrayList<>();
        lineas.add("ISBN,Titulo,Autor,Anio"); // Cabecera
        for (Libro l : lista) {
            lineas.add(l.getIsbn() + "," + l.getTitulo() + "," + l.getAutor() + "," + l.getAnio());
        }
        Files.write(Paths.get(ruta), lineas);
    }

    public static ArrayList<Libro> importarCSV(String ruta) throws IOException {
        ArrayList<Libro> lista = new ArrayList<>();
        List<String> lineas = Files.readAllLines(Paths.get(ruta));
        for (int i = 1; i < lineas.size(); i++) { // Saltamos cabecera
            String[] p = lineas.get(i).split(",");
            if (p.length == 4) {
                lista.add(new Libro(p[0], p[1], p[2], Integer.parseInt(p[3])));
            }
        }
        return lista;
    }

    // --- JSON (Requiere librería Gson) ---
    public static void exportarJSON(List<Libro> lista, String ruta) throws IOException {
        Gson gson = new Gson();
        String json = gson.toJson(lista);
        Files.write(Paths.get(ruta), json.getBytes());
    }

    public static ArrayList<Libro> importarJSON(String ruta) throws IOException {
        Gson gson = new Gson();
        String json = new String(Files.readAllBytes(Paths.get(ruta)));
        return gson.fromJson(json, new TypeToken<ArrayList<Libro>>(){}.getType());
    }

    // --- XML (Requiere librería Jackson XML) ---
    public static void exportarXML(List<Libro> lista, String ruta) throws IOException {
        XmlMapper mapper = new XmlMapper();
        mapper.writeValue(new File(ruta), lista);
    }

    public static ArrayList<Libro> importarXML(String ruta) throws IOException {
        XmlMapper mapper = new XmlMapper();
        return mapper.readValue(new File(ruta), new TypeReference<ArrayList<Libro>>(){});
    }
}