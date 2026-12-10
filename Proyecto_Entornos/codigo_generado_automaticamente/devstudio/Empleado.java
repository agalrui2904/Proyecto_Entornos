package devstudio;

public abstract class Empleado {
    protected String idEmpleado;
    protected String nombre;
    protected double tarifaHora;
    protected boolean disponible;
    public Empleado(String idEmpleado, String nombre, double tarifaHora, boolean disponible) {
        // inicializar atributos
    }
    public String getIdEmpleado() {
        // implementar el método
        return null;
    }
    public void setIdEmpleado(String id) {
        // implementar el método
    }
    public String getNombre() {
        // implementar el método
        return null;
    }
    public void setNombre(String nombre) {
        // implementar el método
    }
    public double getTarifaHora() {
        // implementar el método
        return 0.0;
    }
    public void setTarifaHora(double tarifa) {
        // implementar el método
    }
    public boolean isDisponible() {
        // implementar el método
        return false;
    }
    public void setDisponible(boolean disponible) {
        // implementar el método
    }
    public double calcularCosteJornada(int horas) {
        // implementar el método
        return 0.0;
    }
    public abstract void mostrarFicha();
    public abstract boolean puedeAsignarseAProyecto(int proyectosActuales);
}
