package devstudio;

public class DesarrolladorJunior extends Empleado {
    private DesarrolladorSenior tutorAsignado;
    private ProyectoSoftware proyectoAsignado;
    public DesarrolladorJunior(String idEmpleado, String nombre, double tarifaHora, boolean disponible, DesarrolladorSenior tutorAsignado) {
        // inicializar atributos
    }
    public DesarrolladorSenior getTutorAsignado() {
        // implementar el método
        return null;
    }
    public void setTutorAsignado(DesarrolladorSenior tutor) {
        // implementar el método
    }
    public ProyectoSoftware getProyectoAsignado() {
        // implementar el método
        return null;
    }
    public void asignarProyecto(ProyectoSoftware proyecto) {
        // implementar el método
    }
    public void desvincularProyecto() {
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
