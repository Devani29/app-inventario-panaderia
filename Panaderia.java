// Clase padre 
public class Panaderia {
    // 1. Cambiamos 'private' por 'protected' para permitir la herencia en las subclases
    protected String nombre;
    protected double precio;
    protected int cantidadInventario;

    // 2. Implementación del Constructor.
    // El constructor iniciliza el objeto cuando se instancia.
    public Panaderia(String nombre, double precio, int cantidadInventario) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadInventario = cantidadInventario;
    }

    public void vender(int cantidadVendida) {
        if (cantidadVendida <= cantidadInventario) {
            cantidadInventario -= cantidadVendida;
            System.out.println("Venta exitosa: " + cantidadVendida + "x " + nombre);
        } else {
            System.out.println("Error: No hay suficiente inventario de " + nombre);
        }
    }

    public void reabastecer(int cantidadAgregada) {
        cantidadInventario += cantidadAgregada;
        System.out.println("Se han agregado " + cantidadAgregada + " unidades de " + nombre);
    }

    // Método que será sobrescrito (Overridden) en las clases hijas.
    public void mostrarInfo() {
        System.out.println("---Información de la Tienda ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Inventario disponible: " + cantidadInventario);
        System.out.println("---------------------");
    }
}
