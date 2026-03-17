public class Cafe {
    private String nombre;
    private String tamano;
    private double precio;

    public Cafe(String nombre, String tamano, double precio){
        this.nombre = nombre;
        this.tamano = tamano;
        this.precio = precio;
    }

    public void mostrarTicket(){
        System.out.println("---Ticket---");
        System.out.println("Nombre: "+nombre);
        System.out.println("Tamano: "+tamano);
        System.out.println("Precio: "+precio);
    }
}
