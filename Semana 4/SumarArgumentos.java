public class SumaArgumentos {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Error: Debes introducir exactamente dos números");
            System.err.println("Uso: java SumaArgumentos <num1> <num2>");
            return;
        }

        try {
            double n1 = Double.parseDouble(args[0]);
            double n2 = Double.parseDouble(args[1]);
            double suma = n1 + n2;
            System.out.println("La suma de " + n1 + " + " + n2 + " es: " + suma);

        } catch (NumberFormatException e) {
            System.err.println("Error: Uno de los argumentos no es un número válido");
        }
    }
}