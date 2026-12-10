package empleados;

import proyectos.ProyectoSoftware;

/**
 * Superclase abstracta que define los atributos y comportamientos comunes
 * para todo el personal de DevStudio S.L.
 */
public abstract class Empleado {
    protected String idEmpleado;
    protected String nombre;
    protected double tarifaHora;
    protected boolean disponible;

    public Empleado(String idEmpleado, String nombre, double tarifaHora, boolean disponible) {
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.tarifaHora = tarifaHora;
        this.disponible = disponible;
    }

    // Calcula el coste base por horas imputadas
    public double calcularCosteJornada(int horas) {
        return horas * tarifaHora;
    }

    public abstract void mostrarFicha();
    public abstract boolean puedeAsignarseAProyecto(int proyectosActuales);
    public abstract int getNumProyectos();
    public abstract void asignarProyecto(ProyectoSoftware proyecto);
    public abstract String getTipo();

    // Getters &amp; Setters
    public String getIdEmpleado() { return idEmpleado; }
    public void setIdEmpleado(String idEmpleado) { this.idEmpleado = idEmpleado; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getTarifaHora() { return tarifaHora; }
    public void setTarifaHora(double tarifaHora) { this.tarifaHora = tarifaHora; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}
