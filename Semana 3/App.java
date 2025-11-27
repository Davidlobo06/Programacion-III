import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Person[] personas = new Person[3];

        System.out.println("--- INTRODUCCIÓN DE DATOS ---");

        for (int i = 0; i < personas.length; i++) {
            System.out.println("\nDatos para la persona " + (i + 1) + ":");
            
            personas[i] = new Person(); 

            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();
            personas[i].setNombre(nombre);

            System.out.print("Altura (en metros, ej 1,75): ");
            float altura = Float.parseFloat(scanner.nextLine().replace(",", ".")); 
            personas[i].setAltura(altura);

            System.out.print("Peso (en kg): ");
            float peso = Float.parseFloat(scanner.nextLine().replace(",", "."));
            personas[i].setPeso(peso);
        }

        Person masAlto = personas[0];
        Person masPesado = personas[0];

        System.out.println("\n--- RESULTADOS ---");
        
        for (Person p : personas) {
            System.out.printf("%s tiene un IMC de: %.2f%n", p.getNombre(), p.calcularIMC());

            if (p.getAltura() > masAlto.getAltura()) {
                masAlto = p;
            }
            if (p.getPeso() > masPesado.getPeso()) {
                masPesado = p;
            }
        }

        System.out.println("-----------------------");
        System.out.println("La persona más alta es: " + masAlto.getNombre() + " (" + masAlto.getAltura() + "m)");
        System.out.println("La persona con más peso es: " + masPesado.getNombre() + " (" + masPesado.getPeso() + "kg)");

        scanner.close();
    }
}