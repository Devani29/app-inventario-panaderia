import javax.rmi.CORBA.Tie;

public class main {
    public static void main(String[] args) {
        // 1. Instanciación de objetos usando las Clases Derivadas
        PanDulce concha = new PanDulce("Concha de vainilla", 15.00, 50, true);
        Bebida frappe = new Bebida("Frappé de moka", 45, 10, "Grande");
        

        // 2. Probando la sobrescritura de métodos (mostrarInfo actualizado)
        System.out.println("Estado inicial:");
        concha.mostrarInfo();
        frappe.mostrarInfo();

        System.out.println("\nRealizando ventas y movimientos...");

        // 3. Probando métodos heredados de la clase padre (vender y reabastecer)
        System.out.println("\nRealizando ventas. . .");
        concha.vender(2); // Este método viene de Panaderia.java
        frappe.vender(1); // Este método viene de Panaderia.java

        // 4. Probando métodos exclusivos de las clases hijas
        System.out.println("\nAcciones específicas:"); 
        concha.calentarEnHorno(); // Exclusivo de PanDulce
        frappe.agregarHielo(); // Exclusivo de Bebida
    }
}
