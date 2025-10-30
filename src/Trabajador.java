public class Trabajador extends Persona implements Acciones {
    String cargo;
    public Trabajador(String nombre, int edad, String cargo) {
        super(nombre, edad);
        this.cargo = cargo;
    }
    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Cargo: " + cargo);
    }
    public void trabajar() {
        System.out.println(nombre + " está trabajando como " + cargo + ".");
    }
    public void descansar() {
        System.out.println(nombre + " está descansando.");
    }
}
