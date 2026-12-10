package devstudio;

public class DesarrolladorJunior extends Empleado {
    private DesarrolladorSenior tutorAsignado;
    private ProyectoSoftware proyectoAsignado;

    public DesarrolladorJunior(String idEmpleado, String nombre, double tarifaHora,
            boolean disponible, DesarrolladorSenior tutorAsignado) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.tutorAsignado = tutorAsignado;
        this.proyectoAsignado = null;
    }

    public DesarrolladorSenior getTutorAsignado() {
        return tutorAsignado;
    }

    public void setTutorAsignado(DesarrolladorSenior tutorAsignado) {
        this.tutorAsignado = tutorAsignado;
    }

    public ProyectoSoftware getProyectoAsignado() {
        return proyectoAsignado;
    }

    // Se llama desde ProyectoSoftware cuando la asignación ya ha sido validada.
    void asignarProyecto(ProyectoSoftware proyecto) {
        proyectoAsignado = proyecto;
    }

    public void desvincularProyecto() {
        if (proyectoAsignado != null) {
            proyectoAsignado.quitarEmpleado(this);
        }
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return disponible && proyectosActuales < 1;
    }

    @Override
    public void mostrarFicha() {
        String tutor = tutorAsignado == null ? "Sin tutor" : tutorAsignado.getNombre();
        System.out.println("[JUNIOR] " + nombre + " | ID: " + idEmpleado
                + " | Tarifa: " + tarifaHora + " €/h | Tutor: " + tutor);
    }
}
