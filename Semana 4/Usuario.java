public class Usuario {
    private String nombre;
    private float peso;
    private float altura;

    public Usuario(String nombre, float peso, float altura) {
        this.nombre = nombre;
        this.peso = peso;
        this.altura = altura;
    }

    public float calcularIMC() {
        if (altura <= 0) return 0;
        return peso / (altura * altura);
    }

    public static Usuario crearDesdeArgs(String[] datos) {
        if (datos == null || datos.length < 3) {
            System.err.println("Error: Faltan datos (Nombre, Peso, Altura)");
            return null;
        }

        try {
            String nombre = datos[0];
            float peso = Float.parseFloat(datos[1]);
            float altura = Float.parseFloat(datos[2]);

            // 3. Devolver el objeto
            return new Usuario(nombre, peso, altura);

        } catch (NumberFormatException e) {
            System.err.println("Error: Peso y Altura deben ser números.");
            return null;
        }
    }

    public String getNombre() { return nombre; }
    public float getPeso() { return peso; }
    public float getAltura() { return altura; }
}