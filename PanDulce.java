// Clase derivada 1: Hereda de Panaderia
public class PanDulce extends Panaderia {
    // Atributo único de esta subclase
    private boolean recienHorneado;

    // Constructor de la subclase
    public PanDulce(String nombre, double precio, int cantidadInventario, boolean recienHorneado) {
        // super() llama al constructor de la clase base (Panaderia)
        super(nombre, precio, cantidadInventario);
        this.recienHorneado = recienHorneado;
    }

    // Método exclusivo de esta subclase
    public void calentarEnHorno() {
        System.out.println(nombre + " se está calentando. ¡Huele delicioso!");
    }

    // Sobrescritura de método (Override)
    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // Reutiliza el código del método original de la clase padre
        System.out.println("¿Recién horneado?: " + (recienHorneado ? "Sí" : "No"));
        System.out.println("------------------------------");
    }
}
