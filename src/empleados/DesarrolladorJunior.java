package empleados;

import proyectos.ProyectoSoftware;

public class DesarrolladorJunior extends Empleado {
    private DesarrolladorSenior tutorAsignado;
    private ProyectoSoftware proyectoAsignado;

    public DesarrolladorJunior(String idEmpleado, String nombre, double tarifaHora, boolean disponible, DesarrolladorSenior tutorAsignado) {
        super(idEmpleado, nombre, tarifaHora, disponible);
        this.tutorAsignado = tutorAsignado;
        this.proyectoAsignado = null;
    }

    @Override
    public boolean puedeAsignarseAProyecto(int proyectosActuales) {
        // Regla estricta: solo se permite si no tiene ningún proyecto activo
       return proyectosActuales < 1 && this.proyectoAsignado == null;
    }

    @Override
    public int getNumProyectos() {
        return (proyectoAsignado != null) ? 1 : 0;
    }

    @Override
    public void asignarProyecto(ProyectoSoftware proyecto) {
        this.proyectoAsignado = proyecto;
    }

    public void desvincularProyecto() {
        this.proyectoAsignado = null;
    }

    @Override
    public String getTipo() {
        return "Dev Junior";
    }

    @Override
    public void mostrarFicha() {
        String tutorStr = (tutorAsignado != null) ? tutorAsignado.getNombre() : "Sin tutor";
        String proyStr = (proyectoAsignado != null) ? proyectoAsignado.getNombreProyecto() : "Ninguno";

        System.out.println("--------------------------------------------------");
        System.out.println(" Ficha: [" + idEmpleado + "] " + nombre + " (" + getTipo() + ")");
        System.out.println(" Tarifa     : " + tarifaHora + " euro/h");
        System.out.println(" Tutor      : " + tutorStr);
        System.out.println(" Proyecto   : " + proyStr);
        System.out.println("--------------------------------------------------");
    }

    public DesarrolladorSenior getTutorAsignado() { return tutorAsignado; }
    public void setTutorAsignado(DesarrolladorSenior tutorAsignado) { this.tutorAsignado = tutorAsignado; }
    public ProyectoSoftware getProyectoAsignado() { return proyectoAsignado; }
}
