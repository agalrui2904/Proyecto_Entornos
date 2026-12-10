package devstudio;

public class Tarea {
    private String codigo;
    private String descripcion;
    private int horasEstimadas;
    private int horasReales;
    private EstadoTarea estado;
    private Empleado empleadoAsignado;

    public Tarea(String codigo, String descripcion, int horasEstimadas) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.horasEstimadas = horasEstimadas;
        this.horasReales = 0;
        this.estado = EstadoTarea.PENDIENTE;
        this.empleadoAsignado = null;
    }

    public String getCodigo() { return codigo; }
    public String getDescripcion() { return descripcion; }
    public int getHorasEstimadas() { return horasEstimadas; }
    public int getHorasReales() { return horasReales; }
    public EstadoTarea getEstado() { return estado; }
    public Empleado getEmpleadoAsignado() { return empleadoAsignado; }

    public void imputarHoras(int horas) {
        if (horas <= 0) {
            System.out.println("Las horas deben ser mayores que cero.");
            return;
        }

        horasReales += horas;
        if (horasReales >= horasEstimadas) {
            estado = EstadoTarea.FINALIZADA;
        } else {
            estado = EstadoTarea.EN_PROCESO;
        }
    }

    public void asignarEmpleado(Empleado emp) {
        empleadoAsignado = emp;
    }

    public double calcularCosteTarea() {
        if (empleadoAsignado == null) {
            return 0;
        }
        return empleadoAsignado.calcularCosteJornada(horasReales);
    }
}