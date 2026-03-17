import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println("Nombre del cafe: ");
        String nombre= sc.next();
        System.out.println("Tamano del cafe: ");
        String tamano= sc.next();
        System.out.println("Precio total: ");
        double precio= sc.nextDouble();
        Cafe cf= new Cafe(nombre, tamano, precio);
        cf.mostrarTicket();
    }
}