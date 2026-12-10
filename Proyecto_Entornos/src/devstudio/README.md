# Proyecto POO - DevStudio S.L.

Aplicación de consola para gestionar proyectos, empleados y tareas mediante Programación Orientada a Objetos.

## Requisitos
- JDK instalado (el código es compatible con Java 8 o superior).
- Visual Studio Code con el soporte de Java, o una terminal.

## Estructura
- `Empleado`: clase abstracta común.
- `DesarrolladorJunior`, `DesarrolladorSenior` y `ProjectManager`: subclases de Empleado.
- `Tarea`: registra horas, estado y empleado responsable.
- `EstadoTarea`: enum con los estados de una tarea.
- `ProyectoSoftware`: gestiona el equipo, las tareas, el coste y el progreso.
- `Main`: crea los objetos y prueba las reglas solicitadas.

## Ejecutar desde Visual Studio Code
1. Abre la carpeta `Proyecto_DevStudio`.
2. Abre `src/devstudio/Main.java`.
3. Pulsa **Run** encima del método `main`.

## Ejecutar desde la terminal
Desde la carpeta raíz del proyecto:

```bash
javac -d out src/devstudio/*.java
java -cp out devstudio.Main
```

En Windows también puedes ejecutar esos mismos comandos desde CMD o la terminal de VS Code.

## Decisiones de implementación
- Un Junior solo puede tener un proyecto activo. Se guarda la referencia al proyecto y se bloquea una segunda asignación.
- Senior y ProjectManager pueden estar vinculados a varios proyectos.
- Las tareas guardan un objeto `Empleado`, no una subclase concreta. Así se utiliza polimorfismo al calcular el coste.
- El coste de una tarea es el número de horas reales multiplicado por el coste diario/hora calculado por el empleado.
- El progreso se calcula asignando 100% a una tarea finalizada, 50% a una tarea en proceso y 0% a una pendiente; después se obtiene la media.
- El ProjectManager aparece también en el equipo del proyecto, siguiendo el ejemplo de informe del enunciado.

## Diagramas UML
- `diagrama_clases.puml`: propuesta de diseño inicial.
- `diagrama_inverso.puml`: representación de la estructura final implementada.

Ambos archivos están en la carpeta raíz. Para cumplir la parte de ingeniería inversa automática del enunciado, abre el proyecto en la herramienta UML elegida y genera/importa el diagrama desde las clases Java; después compara el resultado con el diseño inicial.
