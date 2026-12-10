# Proyecto POO - DevStudio S.L.

Aplicación de consola para gestionar proyectos, empleados y tareas mediante POO.

## Requisitos
- JDK 8 o superior.
- Visual Studio Code con Extension Pack for Java, o terminal.

## Estructura
- `src/devstudio/`: código Java organizado en el paquete `devstudio`.
- `diagrama_clases.puml`: diseño inicial UML.
- `diagrama_inverso.puml`: diagrama generado desde las clases compiladas.
- `herramientas/GenerarDiagramaInverso.java`: pequeño generador por reflexión Java.
- `Memoria_Proyecto_DevStudio.pdf`: memoria del proyecto.

## Ejecutar
Desde la carpeta raíz:

```bash
javac -d out src/devstudio/*.java
java -cp out devstudio.Main
```

## Regenerar el diagrama inverso
Después de compilar el proyecto:

```bash
javac -cp out -d out herramientas/GenerarDiagramaInverso.java
java -cp out GenerarDiagramaInverso
```

El programa inspecciona las clases compiladas con reflexión y escribe `diagrama_inverso.puml`.

## Decisiones principales
- `Empleado` es abstracta y contiene los datos comunes.
- `DesarrolladorJunior` tiene un único `proyectoAsignado`; el sistema impide asignarlo a un segundo proyecto mientras siga vinculado al primero.
- `tutorAsignado` es de tipo `DesarrolladorSenior`, por lo que la relación de mentoría del UML existe también en el código.
- `DesarrolladorSenior` y `ProjectManager` mantienen listas de proyectos, por lo que admiten asignación múltiple.
- `Tarea` almacena un `Empleado`; el coste se calcula llamando a `calcularCosteJornada`, aplicando polimorfismo. El Senior suma su plus de especialidad.
- El progreso asigna 100% a tareas finalizadas, 50% a tareas en proceso y 0% a pendientes; calcula después la media.
- El coste total del proyecto suma los costes de sus tareas según las horas reales imputadas.

## Ingeniería directa e inversa
El archivo `diagrama_clases.puml` contiene el diseño UML previo y completo. El archivo inverso se genera leyendo el bytecode Java con la herramienta incluida. PlantUML representa los diagramas, pero no genera por sí mismo el código Java; para acreditar la generación UML → Java automática exigida en el enunciado, abre el diagrama en una herramienta con ingeniería de código (por ejemplo, StarUML o Visual Paradigm), genera las clases base y conserva una captura del proceso. No se afirma que esa operación externa se haya realizado desde este paquete.
