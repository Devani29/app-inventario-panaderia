// Clase derivdad 2: Hereda de Panaderia
public class Bebida extends Panaderia {
    // Atributo único de esta subclase
    private String tamano; // Chico, Mediano, Grande

    public Bebida(String nombre, double precio, int cantidadInventario, String tamano) {
        super(nombre, precio, cantidadInventario);
        this.tamano = tamano;
    }

    // Método exclusivo de esta subclase
    public void agregarHielo() {
        System.out.println("Agregando extra hielo a tu " + nombre + " tamaño " + tamano);
    }

    // Sobrescritura de método (Override)
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tamaño de bebida: " + tamano);
        System.out.println("-----------------------------");
    }
}
