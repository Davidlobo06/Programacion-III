package vista;
import java.util.Scanner;

public class AlmacenVista {
    Scanner sc = new Scanner(System.in);

    public int pedirInt(String s) { System.out.print(s); return Integer.parseInt(sc.nextLine()); }
    public double pedirDouble(String s) { System.out.print(s); return Double.parseDouble(sc.nextLine()); }
    public void mostrarMsg(String s) { System.out.println(s); }
}