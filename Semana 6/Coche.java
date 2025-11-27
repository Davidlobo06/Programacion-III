public class Coche {
    private String matricula;
    private String modelo;
    private double precio;

    public Coche(String matricula, String modelo, double precio) {
        this.matricula = matricula;
        this.modelo = modelo;
        this.precio = precio;
    }

    public String getMatricula() { return matricula; }
    
    @Override
    public String toString() {
        return "Matrícula: " + matricula + " | Modelo: " + modelo + " | Precio: " + precio + "€";
    }
}