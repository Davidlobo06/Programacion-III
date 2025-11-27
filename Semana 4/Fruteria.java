import java.util.Scanner;

public class Fruteria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("--- APERTURA DE CAJA ---");
        
        Producto[] inventario = new Producto[2];
        
        System.out.print("Precio/kg Peras (sin IVA): ");
        double precioPeras = sc.nextDouble();
        inventario[0] = new Producto("Peras", precioPeras);

        System.out.print("Precio/kg Manzanas (sin IVA): ");
        double precioManzanas = sc.nextDouble();
        inventario[1] = new Producto("Manzanas", precioManzanas);

        int numCliente = 1;
        boolean tiendaAbierta = true;

        while (tiendaAbierta) {
            System.out.println("\n--- CLIENTE #" + numCliente + " ---");
            
            double[] kilosComprados = new double[inventario.length];
            double totalFactura = 0;
            for (int i = 0; i < inventario.length; i++) {
                System.out.print("¿Cuántos kg de " + inventario[i].getNombre() + " quiere?: ");
                kilosComprados[i] = sc.nextDouble();
                totalFactura += inventario[i].calcularTotal(kilosComprados[i]);
            }

            System.out.println("\n------------------------------------------------------------");
            System.out.printf("| %-10s | %-8s | %-15s | %-10s |%n", "PRODUCTO", "CANTIDAD", "PRECIO/KG(+IVA)", "TOTAL");
            System.out.println("------------------------------------------------------------");

            for (int i = 0; i < inventario.length; i++) {
                if (kilosComprados[i] > 0) {
                    System.out.printf("| %-10s | %6.2fkg | %12.2f€ | %9.2f€ |%n", 
                        inventario[i].getNombre(),
                        kilosComprados[i],
                        inventario[i].getPrecioConIva(),
                        inventario[i].calcularTotal(kilosComprados[i])
                    );
                }
            }
            System.out.println("------------------------------------------------------------");
            System.out.printf("| %38s | %9.2f€ |%n", "TOTAL A PAGAR", totalFactura);
            System.out.println("------------------------------------------------------------");
            System.out.print("\n¿Atender al siguiente cliente? (s/n): ");
            String respuesta = sc.next();
            if (respuesta.equalsIgnoreCase("n")) {
                tiendaAbierta = false;
                System.out.println("Cerrando caja... ¡Hasta mañana!");
            } else {
                numCliente++;
            }
        }
        sc.close();
    }
}