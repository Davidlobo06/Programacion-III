package modelo;
public class AlmacenModelo {
    // 5 almacenes, 2 productos (0 y 1)
    private int[][] ventas = new int[5][2]; 
    private double[] precios = new double[2]; 

    public void setVenta(int almacen, int prod, int cantidad) {
        ventas[almacen][prod] = cantidad;
    }
    public void setPrecio(int prod, double precio) {
        precios[prod] = precio;
    }
    public double calcularIngresosTotales() {
        double total = 0;
        for (int i = 0; i < 5; i++) {
            total += (ventas[i][0] * precios[0]) + (ventas[i][1] * precios[1]);
        }
        return total;
    }
}