import javax.rmi.CORBA.Tie;

public class main {
    public static void main(String[] args) {
        // 1. Instanciación de objetos a partir de la clase Tienda.
        Panaderia donaChocolate = new Panaderia("Donas de chocolate", 15.00, 50);
        Panaderia empanadaPina = new Panaderia("Empanadas de piña", 10.00, 30);
        Panaderia conchaVainilla = new Panaderia("Conchas de vainilla", 8.00, 20);

        // 2. Prueba de los métodos creados.
        System.out.println("Estado inicial del inventario:");
        donaChocolate.mostrarInfo();
        conchaVainilla.mostrarInfo();

        System.out.println("\nRealizando ventas y movimientos...");

        // Ejecutando el método vender
        donaChocolate.vender(5);
        conchaVainilla.vender(25);  // Esto debe lanzar el error programado por falta de inventario.

        // Ejecutando el método reabastecer
        conchaVainilla.reabastecer(10);
        conchaVainilla.vender(25);  // Ahora sí se podrá realizar la venta.

        System.out.println("\nEstado final del inventario:");
        donaChocolate.mostrarInfo();
        conchaVainilla.mostrarInfo();
    }
}
