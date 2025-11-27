public class Producto {
    private String nombre;
    private double precioSinIva;
    private final double IVA = 0.21;

    public Producto(String nombre, double precioSinIva) {
        this.nombre = nombre;
        this.precioSinIva = precioSinIva;
    }

    public double getPrecioConIva() {
        return precioSinIva * (1 + IVA);
    }

    public double calcularTotal(double kilos) {
        return getPrecioConIva() * kilos;
    }

    public String getNombre() {
        return nombre;
    }
    
    // Setter por si cambia el precio mañana
    public void setPrecioSinIva(double precioSinIva) {
        this.precioSinIva = precioSinIva;
    }
}