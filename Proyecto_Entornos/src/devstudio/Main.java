package devstudio;

public class Main {
    public static void main(String[] args) {
        // 1. crear un ProjectManager, un Senior y dos Junior.
        ProjectManager manager = new ProjectManager(
                "PM-01", "Laura Méndez", 60, true, 300);

        DesarrolladorSenior senior = new DesarrolladorSenior(
                "SR-01", "Carlos Ruiz", 40, true, 8);

        DesarrolladorJunior junior1 = new DesarrolladorJunior(
                "JR-01", "Ana Gómez", 22, true, senior);

        DesarrolladorJunior junior2 = new DesarrolladorJunior(
                "JR-02", "Pablo Díaz", 20, true, senior);

        // 2. crear los proyectos Alfa y Beta.
        ProyectoSoftware proyectoAlfa = new ProyectoSoftware(
                "Proyecto Alfa", "Logística Global S.A.", 4500, manager);
        ProyectoSoftware proyectoBeta = new ProyectoSoftware(
                "Proyecto Beta", "Comercial del Sur S.L.", 6000, manager);

        // 3. el Manager ya queda vinculado al crear cada proyecto.
        // el Senior se asigna a los dos proyectos.
        proyectoAlfa.agregarEmpleado(senior);
        proyectoBeta.agregarEmpleado(senior);

        // 4. el primer Junior se asigna a Alfa.
        proyectoAlfa.agregarEmpleado(junior1);

        // 5. se intenta asignar el mismo Junior a Beta: debe bloquearse.
        System.out.println();
        System.out.println("PRUEBA DE RESTRICCIÓN DEL JUNIOR:");
        proyectoBeta.agregarEmpleado(junior1);

        // se utiliza el segundo Junior en Beta.
        proyectoBeta.agregarEmpleado(junior2);

        // tareas del proyecto Alfa.
        Tarea tarea1 = new Tarea("T-101", "Modelo de Datos", 10);
        tarea1.asignarEmpleado(senior);
        tarea1.imputarHoras(10);
        proyectoAlfa.agregarTarea(tarea1);

        Tarea tarea2 = new Tarea("T-102", "API REST Auth", 20);
        tarea2.asignarEmpleado(junior1);
        tarea2.imputarHoras(15);
        proyectoAlfa.agregarTarea(tarea2);

        Tarea tarea3 = new Tarea("T-103", "Frontend UI", 12);
        tarea3.asignarEmpleado(manager);
        proyectoAlfa.agregarTarea(tarea3);

        // tareas del proyecto Beta.
        Tarea tarea4 = new Tarea("T-201", "Diseño de interfaz", 8);
        tarea4.asignarEmpleado(junior2);
        tarea4.imputarHoras(4);
        proyectoBeta.agregarTarea(tarea4);

        manager.aprobarPresupuesto();
        manager.evaluarRiesgoProyecto();

        // 6. mostrar los informes de ambos proyectos.
        proyectoAlfa.generarInforme();
        proyectoBeta.generarInforme();
    }
}
