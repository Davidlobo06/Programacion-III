public class AppIMC {
    public static void main(String[] args) {
        Usuario user = Usuario.crearDesdeArgs(args);

        if (user == null) {
            System.out.println("Uso: java AppIMC <Nombre> <Peso> <Altura>");
            return;
        }

        System.out.println("------------------------------------------------");
        System.out.printf("| %-10s | %-8s | %-8s | %-8s |%n", "NOMBRE", "PESO", "ALTURA", "IMC");
        System.out.println("------------------------------------------------");
        
        System.out.printf("| %-10s | %6.2fkg | %6.2fm | %8.2f |%n", 
            user.getNombre(), 
            user.getPeso(), 
            user.getAltura(), 
            user.calcularIMC()
        );
        System.out.println("------------------------------------------------");
    }
}