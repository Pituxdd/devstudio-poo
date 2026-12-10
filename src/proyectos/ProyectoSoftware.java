package proyectos;

import java.util.ArrayList;
import empleados.DesarrolladorJunior;
import empleados.Empleado;
import empleados.ProjectManager;

public class ProyectoSoftware {
    private String nombreProyecto;
    private String cliente;
    private double presupuestoMaximo;
    private ProjectManager managerResponsable;
    private ArrayList<Empleado> equipoTrabajo;
    private ArrayList<Tarea> listaTareas;

    public ProyectoSoftware(String nombreProyecto, String cliente, double presupuestoMaximo) {
        this.nombreProyecto = nombreProyecto;
        this.cliente = cliente;
        this.presupuestoMaximo = presupuestoMaximo;
        this.managerResponsable = null;
        this.equipoTrabajo = new ArrayList<>();
        this.listaTareas = new ArrayList<>();
    }

    public boolean agregarEmpleado(Empleado emp) {
        if (emp == null) return false;

        // Comprobación de la regla de asignación para Junior
        if (emp instanceof DesarrolladorJunior) {
            if (!emp.puedeAsignarseAProyecto(emp.getNumProyectos())) {
                DesarrolladorJunior jr = (DesarrolladorJunior) emp;
                String proyAct = (jr.getProyectoAsignado() != null) ? jr.getProyectoAsignado().getNombreProyecto() : "otro proyecto";
                System.out.println("\n[ALERTA SISTEMA]: El DesarrolladorJunior '" + emp.getNombre() +
                        "' ya está asignado/a al '" + proyAct + "' y NO puede sumarse a un segundo proyecto.");
                return false;
            }
        }

        if (emp instanceof ProjectManager) {
            this.managerResponsable = (ProjectManager) emp;
        }

        if (!equipoTrabajo.contains(emp)) {
            equipoTrabajo.add(emp);
            emp.asignarProyecto(this);
            System.out.println("[OK] + " + emp.getNombre() + " (" + emp.getTipo() + ") asignado/a a " + nombreProyecto);
            return true;
        }
        return false;
    }

    public void agregarTarea(Tarea tarea) {
        if (tarea != null && !listaTareas.contains(tarea)) {
            listaTareas.add(tarea);
        }
    }

    public double calcularCosteTotal() {
        double total = 0.0;
        for (Tarea t : listaTareas) {
            total += t.calcularCosteTarea();
        }
        return total;
    }

    public double calcularProgreso() {
        if (listaTareas.isEmpty()) return 0.0;
        int completadas = 0;
        for (Tarea t : listaTareas) {
            if (t.getEstado() == EstadoTarea.FINALIZADA) completadas++;
        }
        return (completadas * 100.0) / listaTareas.size();
    }

    public void generarInforme() {
        String pmNombre = (managerResponsable != null) ? managerResponsable.getNombre() : "Sin asignar";
        System.out.println("================================================================================");
        System.out.println(" PANEL DE CONTROL DE PROYECTO - DEVSTUDIO S.L.");
        System.out.println("================================================================================");
        System.out.println("PROYECTO:  " + nombreProyecto);
        System.out.println("MANAGER:   " + pmNombre);
        System.out.println("CLIENTE:   " + cliente);
        System.out.printf("ESTADO:    %.0f%% Completado%n", calcularProgreso());
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("EQUIPO ASIGNADO:");

        for (Empleado emp : equipoTrabajo) {
            String maxTag = (emp instanceof DesarrolladorJunior) ? " (MÁX 1)" : "";
            System.out.printf("  - [%s] %-18s (%-14s) - %4.1f euro/h | Proyectos: %d%s%n",
                    emp.getIdEmpleado(), emp.getNombre(), emp.getTipo(), emp.getTarifaHora(), emp.getNumProyectos(), maxTag);
        }

        System.out.println("\nLISTADO DE TAREAS:");
        for (Tarea t : listaTareas) {
            String statusIcon = (t.getEstado() == EstadoTarea.FINALIZADA) ? "[v]" : (t.getEstado() == EstadoTarea.EN_PROCESO) ? "[~]" : "[ ]";
            String resp = (t.getEmpleadoAsignado() != null) ? t.getEmpleadoAsignado().getNombre() : "Nadie";
            System.out.printf("  %s %-6s | %-24s (Asignado: %-12s) | %2dh | %s%n",
                    statusIcon, t.getCodigo(), t.getDescripcion(), resp, t.getHorasReales(), t.getEstado());
        }

        double acumulado = calcularCosteTotal();
        System.out.println("\nRESUMEN FINANCIERO:");
        System.out.printf("  - Coste Acumulado: %10.2f euros%n", acumulado);
        System.out.printf("  - Presupuesto Máx: %10.2f euros (Margen restante: %.2f euros)%n", presupuestoMaximo, presupuestoMaximo - acumulado);
        System.out.println("================================================================================\n");
    }

    public String getNombreProyecto() { return nombreProyecto; }
    public String getCliente() { return cliente; }
    public double getPresupuestoMaximo() { return presupuestoMaximo; }
    public ProjectManager getManagerResponsable() { return managerResponsable; }
    public ArrayList<Empleado> getEquipoTrabajo() { return equipoTrabajo; }
    public ArrayList<Tarea> getListaTareas() { return listaTareas; }
}