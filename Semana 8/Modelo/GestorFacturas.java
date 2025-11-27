package modelo;

import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;

public class GestorFacturas {
    private ArrayList<Factura> facturas = new ArrayList<>();

    public void leerTSV(String ruta) throws IOException {
        List<String> lineas = Files.readAllLines(Paths.get(ruta));
        facturas.clear();
        for (String linea : lineas) {
            String[] campos = linea.split("\t"); // Separador TABULADOR
            if (campos.length >= 8) {
                // Parsear datos (ojo al orden del enunciado)
                facturas.add(new Factura(
                    campos[0], Double.parseDouble(campos[1].replace(",", ".")), 
                    campos[2], Double.parseDouble(campos[3].replace(",", ".")),
                    campos[4], campos[5], campos[6], Double.parseDouble(campos[7].replace(",", "."))
                ));
            }
        }
    }

    public List<Factura> filtrarPorImporteMinimo(double min) {
        ArrayList<Factura> filtradas = new ArrayList<>();
        for (Factura f : facturas) {
            if (f.getImporteFinal() > min) filtradas.add(f);
        }
        return filtradas;
    }

    public void exportarHTML(String rutaSalida) throws IOException {
        StringBuilder html = new StringBuilder("<html><body><table border='1'><tr><th>Cliente</th><th>Concepto</th><th>Total</th></tr>");
        for (Factura f : facturas) {
            html.append(f.toHTMLRow());
        }
        html.append("</table></body></html>");
        Files.write(Paths.get(rutaSalida), html.toString().getBytes());
    }

    public void exportarCSV(String rutaSalida) throws IOException {
        List<String> lineas = new ArrayList<>();
        lineas.add("Cliente,NIF,Total");
        for (Factura f : facturas) lineas.add(f.toCSV());
        Files.write(Paths.get(rutaSalida), lineas);
    }
    
    public List<Factura> getFacturas() { return facturas; }
}