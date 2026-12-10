package devstudio;

import java.util.ArrayList;

public class DesarrolladorSenior extends Empleado {
    private double plusEspecialidad;
    private ArrayList<ProyectoSoftware> listaProyectos;

    public DesarrolladorSenior(String idEmpleado, String nombre, double tarifaHora,
            boolean disponible, double plusEspecialidad) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.plusEspecialidad = plusEspecialidad;
        this.listaProyectos = new ArrayList<ProyectoSoftware>();
    }

    public double getPlusEspecialidad() {
        return plusEspecialidad;
    }

    public void setPlusEspecialidad(double plusEspecialidad) {
        this.plusEspecialidad = plusEspecialidad;
    }

    public ArrayList<ProyectoSoftware> getListaProyectos() {
        return listaProyectos;
    }

    public void agregarProyecto(ProyectoSoftware proyecto) {
        if (!listaProyectos.contains(proyecto)) {
            listaProyectos.add(proyecto);
        }
    }

    public void quitarProyecto(ProyectoSoftware proyecto) {
        listaProyectos.remove(proyecto);
    }

    @Override
    public double calcularCosteJornada(int horas) {
        return horas * (tarifaHora + plusEspecialidad);
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return disponible;
    }

    @Override
    public void mostrarFicha() {
        System.out.println("[SENIOR] " + nombre + " | ID: " + idEmpleado
                + " | Tarifa total: " + (tarifaHora + plusEspecialidad) + " €/h"
                + " | Proyectos: " + listaProyectos.size());
    }
}
