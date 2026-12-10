package empleados;

import java.util.ArrayList;
import proyectos.ProyectoSoftware;

public class ProjectManager extends Empleado {
    private double plusGestion;
    private ArrayList<ProyectoSoftware> listaProyectosLiderados;

    public ProjectManager(String idEmpleado, String nombre, double tarifaHora, boolean disponible, double plusGestion) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.plusGestion = plusGestion;
        this.listaProyectosLiderados = new ArrayList<>();
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return true;
    }

    @Override
    public int getNumProyectos() {
        return listaProyectosLiderados.size();
    }

    @Override
    public void asignarProyecto(ProyectoSoftware proyecto) {
        if (!listaProyectosLiderados.contains(proyecto)) {
            listaProyectosLiderados.add(proyecto);
        }
    }

    @Override
    public String getTipo() {
        return "Project Manager";
    }

    public boolean aprobarPresupuesto(ProyectoSoftware proyecto) {
        boolean ok = proyecto.calcularCosteTotal() <= proyecto.getPresupuestoMaximo();
        System.out.printf(">> Presupuesto '%s': %s (Coste: %.2f euros / Máx: %.2f euros)%n",
                proyecto.getNombreProyecto(), ok ? "APROBADO" : "RECHAZADO", proyecto.calcularCosteTotal(), proyecto.getPresupuestoMaximo());
        return ok;
    }

    public String evaluarRiesgoProyecto(ProyectoSoftware proyecto) {
        if (proyecto.getPresupuestoMaximo() <= 0) return "DESCONOCIDO";
        double consumo = (proyecto.calcularCosteTotal() / proyecto.getPresupuestoMaximo()) * 100.0;
        String riesgo = (consumo < 50.0) ? "BAJO" : (consumo < 90.0) ? "MEDIO" : "ALTO";
        System.out.printf(">> Riesgo '%s': %s (%.1f%% consumido)%n", proyecto.getNombreProyecto(), riesgo, consumo);
        return riesgo;
    }

    @Override
    public void mostrarFicha() {
        System.out.println("--------------------------------------------------");
        System.out.println(" Ficha: [" + idEmpleado + "] " + nombre + " (" + getTipo() + ")");
        System.out.println(" Tarifa     : " + tarifaHora + " euro/h (+ Plus gestión: " + plusGestion + " euros)");
        System.out.println(" Liderando  : " + listaProyectosLiderados.size() + " proyectos");
        System.out.println("--------------------------------------------------");
    }

    public double getPlusGestion() { return plusGestion; }
    public void setPlusGestion(double plusGestion) { this.plusGestion = plusGestion; }
    public ArrayList<ProyectoSoftware> getListaProyectosLiderados() { return listaProyectosLiderados; }
}