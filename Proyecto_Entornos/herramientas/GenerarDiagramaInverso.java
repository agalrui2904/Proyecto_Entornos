import java.lang.reflect.*;
import java.io.*;
import java.util.*;


public class GenerarDiagramaInverso {
    public static void main(String[] args) throws Exception {
        String[] nombres = {"Empleado", "DesarrolladorJunior", "DesarrolladorSenior", "ProjectManager", "ProyectoSoftware", "Tarea", "EstadoTarea"};
        Class<?>[] clases = new Class<?>[nombres.length];
        for (int i = 0; i < nombres.length; i++) clases[i] = Class.forName("devstudio." + nombres[i]);
        PrintWriter salida = new PrintWriter(new FileWriter("diagrama_inverso.puml"));
        salida.println("@startuml\nskinparam classAttributeIconSize 0\nskinparam shadowing false\ntitle DevStudio S.L. - Generado desde bytecode (ingeniería inversa)");
        for (Class<?> clase : clases) {
            if (clase.isEnum()) {
                salida.println("enum " + clase.getSimpleName() + " {");
                for (Object constante : clase.getEnumConstants()) salida.println("  " + constante);
                salida.println("}");
                continue;
            }
            salida.println((Modifier.isAbstract(clase.getModifiers()) ? "abstract class " : "class ") + clase.getSimpleName() + " {");
            for (Field campo : clase.getDeclaredFields()) {
                if (!campo.isSynthetic()) salida.println("  " + visibilidad(campo.getModifiers()) + " " + campo.getName() + " : " + tipo(campo.getGenericType()));
            }
            for (Constructor<?> c : clase.getDeclaredConstructors()) if (Modifier.isPublic(c.getModifiers())) salida.println("  + " + clase.getSimpleName() + "(" + parametros(c.getParameterTypes()) + ")");
            for (Method m : clase.getDeclaredMethods()) if (!m.isSynthetic() && !m.isBridge()) salida.println("  " + visibilidad(m.getModifiers()) + " " + m.getName() + "(" + parametros(m.getParameterTypes()) + ") : " + tipo(m.getGenericReturnType()));
            salida.println("}");
        }
        for (Class<?> clase : clases) {
            Class<?> padre = clase.getSuperclass();
            if (padre != null && padre != Object.class && padre.getName().startsWith("devstudio.")) salida.println(padre.getSimpleName() + " <|-- " + clase.getSimpleName());
        }
        salida.println("ProyectoSoftware \"1\" o-- \"0..*\" Empleado : equipoTrabajo");
        salida.println("ProyectoSoftware \"1\" *-- \"0..*\" Tarea : listaTareas");
        salida.println("ProyectoSoftware \"1\" --> \"1\" ProjectManager : managerResponsable");
        salida.println("Tarea \"0..*\" --> \"0..1\" Empleado : empleadoAsignado");
        salida.println("DesarrolladorJunior \"0..*\" --> \"0..1\" DesarrolladorSenior : tutorAsignado\n@enduml");
        salida.close();
        System.out.println("Generado: diagrama_inverso.puml");
    }
    private static String visibilidad(int m) { if (Modifier.isPublic(m)) return "+"; if (Modifier.isProtected(m)) return "#"; if (Modifier.isPrivate(m)) return "-"; return "~"; }
    private static String parametros(Class<?>[] tipos) { StringJoiner j = new StringJoiner(", "); for (int i=0;i<tipos.length;i++) j.add("arg"+i+" : "+tipos[i].getSimpleName()); return j.toString(); }
    private static String tipo(Type t) { return t.getTypeName().replace("devstudio.", "").replace("java.util.", ""); }
}
