package devstudio;

import java.util.ArrayList;

public class ProjectManager extends Empleado {
    public ProjectManager(String idEmpleado, String nombre, double tarifaHora, boolean disponible, double plusGestion) {
        // inicializar atributos
    }
    private double plusGestion;
    private ArrayList<ProyectoSoftware> listaProyectosLiderados;
    public double getPlusGestion() {
        // implementar el método
        return 0.0;
    }
    public void setPlusGestion(double plus) {
        // implementar el método
    }
    public ArrayList<ProyectoSoftware> getListaProyectosLiderados() {
        // implementar el método
        return null;
    }
    public void agregarProyectoLiderado(ProyectoSoftware proyecto) {
        // implementar el método
    }
    public void quitarProyectoLiderado(ProyectoSoftware proyecto) {
        // implementar el método
    }
    public void aprobarPresupuesto() {
        // implementar el método
    }
    public void evaluarRiesgoProyecto() {
        // implementar el método
    }
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        // implementar el método
        return false;
    }
    public void mostrarFicha() {
        // implementar el método
    }
}
