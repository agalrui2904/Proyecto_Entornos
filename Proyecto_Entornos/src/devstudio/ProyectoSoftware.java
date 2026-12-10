package devstudio;

import java.util.ArrayList;

public class ProyectoSoftware {
    private String nombreProyecto;
    private String cliente;
    private double presupuestoMaximo;
    private ProjectManager managerResponsable;
    private ArrayList<Empleado> equipoTrabajo;
    private ArrayList<Tarea> listaTareas;

    public ProyectoSoftware(String nombreProyecto, String cliente, double presupuestoMaximo,
            ProjectManager managerResponsable) {
        this.nombreProyecto = nombreProyecto;
        this.cliente = cliente;
        this.presupuestoMaximo = presupuestoMaximo;
        this.managerResponsable = managerResponsable;
        this.equipoTrabajo = new ArrayList<Empleado>();
        this.listaTareas = new ArrayList<Tarea>();

        if (managerResponsable != null) {
            equipoTrabajo.add(managerResponsable);
            managerResponsable.agregarProyectoLiderado(this);
        }
    }

    public String getNombreProyecto() { return nombreProyecto; }
    public String getCliente() { return cliente; }
    public double getPresupuestoMaximo() { return presupuestoMaximo; }
    public ProjectManager getManagerResponsable() { return managerResponsable; }
    public ArrayList<Empleado> getEquipoTrabajo() { return equipoTrabajo; }
    public ArrayList<Tarea> getListaTareas() { return listaTareas; }

    public boolean agregarEmpleado(Empleado emp) {
        if (emp == null) {
            System.out.println("No se puede asignar un empleado vacío.");
            return false;
        }
        if (equipoTrabajo.contains(emp)) {
            return true;
        }

        int proyectosActuales = 0;
        if (emp instanceof DesarrolladorJunior) {
            DesarrolladorJunior junior = (DesarrolladorJunior) emp;
            if (junior.getProyectoAsignado() != null) {
                proyectosActuales = 1;
            }
        } else if (emp instanceof DesarrolladorSenior) {
            proyectosActuales = ((DesarrolladorSenior) emp).getListaProyectos().size();
        } else if (emp instanceof ProjectManager) {
            proyectosActuales = ((ProjectManager) emp).getListaProyectosLiderados().size();
        }

        if (!emp.puedeAsignarseAProyecto(proyectosActuales)) {
            System.out.println("[ALERTA SISTEMA] " + emp.getNombre()
                    + " ya tiene el máximo de proyectos o no está disponible. "
                    + "No se puede asignar a " + nombreProyecto + ".");
            return false;
        }

        equipoTrabajo.add(emp);
        if (emp instanceof DesarrolladorJunior) {
            ((DesarrolladorJunior) emp).asignarProyecto(this);
        } else if (emp instanceof DesarrolladorSenior) {
            ((DesarrolladorSenior) emp).agregarProyecto(this);
        } else if (emp instanceof ProjectManager) {
            ((ProjectManager) emp).agregarProyectoLiderado(this);
        }
        return true;
    }

    public void quitarEmpleado(Empleado emp) {
        if (emp == null || !equipoTrabajo.remove(emp)) {
            return;
        }
        if (emp instanceof DesarrolladorJunior) {
            ((DesarrolladorJunior) emp).asignarProyecto(null);
        } else if (emp instanceof DesarrolladorSenior) {
            ((DesarrolladorSenior) emp).quitarProyecto(this);
        } else if (emp instanceof ProjectManager) {
            ((ProjectManager) emp).quitarProyectoLiderado(this);
        }
    }

    public void agregarTarea(Tarea tarea) {
        if (tarea != null && !listaTareas.contains(tarea)) {
            listaTareas.add(tarea);
        }
    }

    public double calcularCosteTotal() {
        double coste = 0;
        for (Tarea tarea : listaTareas) {
            coste += tarea.calcularCosteTarea();
        }
        return coste;
    }

    public double calcularProgreso() {
        if (listaTareas.isEmpty()) {
            return 0;
        }
        double progreso = 0;
        for (Tarea tarea : listaTareas) {
            if (tarea.getEstado() == EstadoTarea.FINALIZADA) {
                progreso += 100;
            } else if (tarea.getEstado() == EstadoTarea.EN_PROCESO) {
                progreso += 50;
            }
        }
        return progreso / listaTareas.size();
    }

    public void generarInforme() {
        System.out.println();
        System.out.println("==============================================================");
        System.out.println("       PANEL DE CONTROL DE PROYECTO - DEVSTUDIO S.L.");
        System.out.println("==============================================================");
        System.out.println("PROYECTO:  " + nombreProyecto);
        System.out.println("MANAGER:   " + (managerResponsable == null ? "Sin asignar"
                : managerResponsable.getNombre() + " | Plus gestión: "
                + String.format("%.2f", managerResponsable.getPlusGestion()) + " €"));
        System.out.println("CLIENTE:   " + cliente);
        System.out.println("ESTADO:    " + String.format("%.1f", calcularProgreso()) + "% completado");
        System.out.println("--------------------------------------------------------------");
        System.out.println("EQUIPO ASIGNADO:");

        for (Empleado emp : equipoTrabajo) {
            String tipo = emp.getClass().getSimpleName();
            String proyectos = "";
            double tarifaMostrada = emp.getTarifaHora();
            if (emp instanceof DesarrolladorJunior) {
                proyectos = " | Proyectos: 1 (MÁX)";
            } else if (emp instanceof DesarrolladorSenior) {
                DesarrolladorSenior senior = (DesarrolladorSenior) emp;
                proyectos = " | Proyectos: " + senior.getListaProyectos().size();
                tarifaMostrada += senior.getPlusEspecialidad();
            } else if (emp instanceof ProjectManager) {
                proyectos = " | Proyectos: "
                        + ((ProjectManager) emp).getListaProyectosLiderados().size();
            }
            System.out.println(" • [" + emp.getIdEmpleado() + "] " + emp.getNombre()
                    + " (" + tipo + ") - " + String.format("%.2f", tarifaMostrada)
                    + " €/h" + proyectos);
        }

        System.out.println();
        System.out.println("LISTADO DE TAREAS:");
        for (Tarea tarea : listaTareas) {
            String marca = tarea.getEstado() == EstadoTarea.FINALIZADA ? "[X]"
                    : tarea.getEstado() == EstadoTarea.EN_PROCESO ? "[~]" : "[ ]";
            String empleado = tarea.getEmpleadoAsignado() == null ? "Sin asignar"
                    : tarea.getEmpleadoAsignado().getNombre();
            System.out.println(marca + " " + tarea.getCodigo() + " | " + tarea.getDescripcion()
                    + " (Asignado: " + empleado + ") | " + tarea.getHorasReales()
                    + "h | " + tarea.getEstado());
        }

        double coste = calcularCosteTotal();
        System.out.println();
        System.out.println("RESUMEN FINANCIERO:");
        System.out.println(" • Coste acumulado: " + String.format("%.2f", coste) + " €");
        System.out.println(" • Presupuesto máximo: " + String.format("%.2f", presupuestoMaximo)
                + " € (Margen restante: " + String.format("%.2f", presupuestoMaximo - coste) + " €)");
        System.out.println("==============================================================");
    }
}
