package empleados;

import java.util.ArrayList;
import proyectos.ProyectoSoftware;
public class DesarrolladorSenior extends Empleado {
    private double plusEspecialidad;
    private ArrayList<ProyectoSoftware> listaProyectos;

    public DesarrolladorSenior(String idEmpleado, String nombre, double tarifaHora, boolean disponible, double plusEspecialidad) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.plusEspecialidad = plusEspecialidad;
        this.listaProyectos = new ArrayList<>();
    }

    @Override
    public double calcularCosteJornada(int horas) {
        // La tarifa por hora incluye el complemento por especialidad
        return horas * (tarifaHora + plusEspecialidad);
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        return true; // Sin límite de asignaciones
    }

    @Override
    public int getNumProyectos() {
        return listaProyectos.size();
    }

    @Override
    public void asignarProyecto(ProyectoSoftware proyecto) {
        if (!listaProyectos.contains(proyecto)) {
            listaProyectos.add(proyecto);
        }
    }

    @Override
    public String getTipo() {
        return "Dev Senior";
    }

    @Override
    public void mostrarFicha() {
        System.out.println("--------------------------------------------------");
        System.out.println(" Ficha: [" + idEmpleado + "] " + nombre + " (" + getTipo() + ")");
        System.out.println(" Tarifa     : " + tarifaHora + " euro/h (+ Plus especialidad: " + plusEspecialidad + " euro/h)");
        System.out.println(" Proyectos  : " + listaProyectos.size() + " asignados");
        System.out.println("--------------------------------------------------");
    }

    public double getPlusEspecialidad() { return plusEspecialidad; }
    public void setPlusEspecialidad(double plusEspecialidad) { this.plusEspecialidad = plusEspecialidad; }
    public ArrayList<ProyectoSoftware> getListaProyectos() { return listaProyectos; }
}