package paquete1;

public class Clase1 {
    // 1. PUBLIC: Visible desde cualquier lugar
    public int atPublico = 1;

    // 2. (DEFAULT/PACKAGE): Visible solo en 'paquete1'
    int atPaquete = 2; 

    // 3. PROTECTED: Visible en 'paquete1' y en Hijos (aunque estén lejos)
    protected int atProtegido = 3;

    // 4. PRIVATE: Solo visible dentro de ESTA clase (Clase1)
    private int atPrivado = 4;

    // Métodos de prueba (mismos modificadores)
    public void mPublico() { }
    void mPaquete() { }
    protected void mProtegido() { }
    private void mPrivado() { }
}