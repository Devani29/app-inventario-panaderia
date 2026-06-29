// Clase principal que representa un producto en el inventario. 
public class Panaderia {
    // 1. Declaración de atributos (características del objeto)
    private String nombre;
    private double precio;
    private int cantidadInventario;

    // 2. Implementación del Constructor.
    // El constructor iniciliza el objeto cuando se instancia.
    public Panaderia(String nombre, double precio, int cantidadInventario) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadInventario = cantidadInventario;
    }

    // 3. Uso de métodos
    // Método para simular la venta de una panadería y reducir el inventario. 
    public void vender(int cantidadVendida) {
        if (cantidadVendida <= cantidadInventario) {
            cantidadInventario -= cantidadVendida;
            System.out.println("Venta exitosa: " + cantidadVendida + "x " + nombre);
        } else {
            System.out.println("Error: No hay suficiente inventario de " + nombre);
        }
    }

    // Método para agregar más unidades al inventario.
    public void reabastecer(int cantidadAgregada) {
        cantidadInventario += cantidadAgregada;
        System.out.println("Se han agregado " + cantidadAgregada + " unidades de " + nombre);
    }

    // Método para mostrar la información actual del objeto.
    public void mostrarInfo() {
        System.out.println("---Información de la Tienda ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Inventario disponible: " + cantidadInventario);
        System.out.println("---------------------");
    }
}
