package proyectos;

import empleados.Empleado;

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

    public void imputarHoras(int horas) {
        if (horas <= 0) return;
        this.horasReales += horas;
        this.estado = (this.horasReales >= this.horasEstimadas) ? EstadoTarea.FINALIZADA : EstadoTarea.EN_PROCESO;
    }

    public void asignarEmpleado(Empleado emp) {
        this.empleadoAsignado = emp;
    }

    // Polimorfismo: delega la tarifa en el empleado que tiene asignado
    public double calcularCosteTarea() {
        return (empleadoAsignado != null) ? empleadoAsignado.calcularCosteJornada(horasReales) : 0.0;
    }

    // Getters & Setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public int getHorasEstimadas() { return horasEstimadas; }
    public void setHorasEstimadas(int horasEstimadas) { this.horasEstimadas = horasEstimadas; }
    public int getHorasReales() { return horasReales; }
    public EstadoTarea getEstado() { return estado; }
    public void setEstado(EstadoTarea estado) { this.estado = estado; }
    public Empleado getEmpleadoAsignado() { return empleadoAsignado; }
}