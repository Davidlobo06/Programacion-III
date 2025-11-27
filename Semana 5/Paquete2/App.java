package paquete2;

import paquete1.Clase1;
// import paquete1.Clase2; // ❌ ERROR: Clase2 is not visible (es package-private)

public class App {
    public static void main(String[] args) {
        
        // --- PRUEBA CON CLASE 1 ---
        Clase1 c1 = new Clase1();

        // 1. Acceso Público -> ✅ OK
        System.out.println("Público: " + c1.atPublico);

        // 2. Acceso Paquete (Default) -> ❌ ERROR DE COMPILACIÓN
        // System.out.println(c1.atPaquete); 
        // "The field Clase1.atPaquete is not visible" (Estamos en paquete2)

        // 3. Acceso Protegido -> ❌ ERROR DE COMPILACIÓN
        // System.out.println(c1.atProtegido);
        // "The field Clase1.atProtegido is not visible" (App no es hija de Clase1)

        // 4. Acceso Privado -> ❌ ERROR DE COMPILACIÓN
        // System.out.println(c1.atPrivado);
        // "The field Clase1.atPrivado is not visible"

        
        // --- PRUEBA CON CLASE 2 ---
        // Clase2 c2 = new Clase2(); // ❌ ERROR: Clase2 cannot be resolved to a type
    }
}