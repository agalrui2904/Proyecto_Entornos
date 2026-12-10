package devstudio;

import java.util.ArrayList;

public class ProjectManager extends Empleado {
    private double plusGestion;
    private ArrayList<ProyectoSoftware> listaProyectosLiderados;

    public ProjectManager(String idEmpleado, String nombre, double tarifaHora,
            boolean disponible, double plusGestion) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.plusGestion = plusGestion;
        this.listaProyectosLiderados = new ArrayList<ProyectoSoftware>();
    }

    public double getPlusGestion() {
        return plusGestion;
    }

    public void setPlusGestion(double plusGestion) {
        this.plusGestion = plusGestion;
    }

    public ArrayList<ProyectoSoftware> getListaProyectosLiderados() {
        return listaProyectosLiderados;
    }

    public void agregarProyectoLiderado(ProyectoSoftware proyecto) {
        if (!listaProyectosLiderados.contains(proyecto)) {
            listaProyectosLiderados.add(proyecto);
        }
    }

    public void quitarProyectoLiderado(ProyectoSoftware proyecto) {
        listaProyectosLiderados.remove(proyecto);
    }

    public void aprobarPresupuesto() {
        System.out.println("Presupuesto aprobado por " + nombre + ".");
    }

    public void evaluarRiesgoProyecto() {
        System.out.println("Evaluación de riesgos realizada por " + nombre + ".");
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return disponible;
    }

    @Override
    public void mostrarFicha() {
        System.out.println("[PROJECT MANAGER] " + nombre + " | ID: " + idEmpleado
                + " | Tarifa: " + tarifaHora + " €/h | Plus gestión: "
                + plusGestion + " € | Proyectos: " + listaProyectosLiderados.size());
    }
}
