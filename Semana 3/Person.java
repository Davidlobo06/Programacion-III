public class Person {
    private String nombre;
    private float altura;
    private float peso;

  
    public Person() {
        this.nombre = "Desconocido";
        this.altura = 0.0f;
        this.peso = 0.0f;
    }

    public Person(String nombre, float altura, float peso) {
        this.nombre = nombre;
        this.altura = altura;
        this.peso = peso;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public float getAltura() { return altura; }
    public void setAltura(float altura) { this.altura = altura; }

    public float getPeso() { return peso; }
    public void setPeso(float peso) { this.peso = peso; }


    public float calcularIMC() {
        if (this.altura <= 0) {
            System.err.println("Error: La altura no es válida para calcular IMC");
            return -1;
        }
        return this.peso / (this.altura * this.altura);
    }

    @Override
    public String toString() {
        return "Person{nombre='" + nombre + "', altura=" + altura + ", peso=" + peso + "}";
    }
}