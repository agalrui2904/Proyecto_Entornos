package devstudio;

import java.util.ArrayList;

public class DesarrolladorSenior extends Empleado {
    public DesarrolladorSenior(String idEmpleado, String nombre, double tarifaHora, boolean disponible, double plusEspecialidad) {
        // inicializar atributos
    }
    private double plusEspecialidad;
    private ArrayList<ProyectoSoftware> listaProyectos;
    public double getPlusEspecialidad() {
        // implementar el método
        return 0.0;
    }
    public void setPlusEspecialidad(double plus) {
        // implementar el método
    }
    public ArrayList<ProyectoSoftware> getListaProyectos() {
        // implementar el método
        return null;
    }
    public void agregarProyecto(ProyectoSoftware proyecto) {
        // implementar el método
    }
    public void quitarProyecto(ProyectoSoftware proyecto) {
        // implementar el método
    }
    public double calcularCosteJornada(int horas) {
        // implementar el método
        return 0.0;
    }
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        // implementar el método
        return false;
    }
    public void mostrarFicha() {
        // implementar el método
    }
}
