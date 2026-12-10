package app;

import empleados.DesarrolladorJunior;
import empleados.DesarrolladorSenior;
import empleados.ProjectManager;
import proyectos.ProyectoSoftware;
import proyectos.Tarea;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== INICIALIZANDO DEVSTUDIO MOTOR POO ===\n");

        // 1. Instanciación del personal
        ProjectManager laura = new ProjectManager("PM-01", "Laura Méndez", 60.0, true, 300.0);
        DesarrolladorSenior carlos = new DesarrolladorSenior("SR-01", "Carlos Ruiz", 48.0, true, 10.0);
        DesarrolladorJunior ana = new DesarrolladorJunior("JR-01", "Ana Gómez", 22.0, true, carlos);
        DesarrolladorJunior pablo = new DesarrolladorJunior("JR-02", "Pablo Torres", 20.0, true, carlos);

        // 2. Creación de proyectos
        ProyectoSoftware alfa = new ProyectoSoftware("Portal E-Commerce B2B (Alfa)", "Logística Global S.A.", 4500.0);
        ProyectoSoftware beta = new ProyectoSoftware("App Móvil Corporativa (Beta)", "Banca Norte S.L.", 6000.0);

        // 3. Asignación múltiple para PM y Senior
        alfa.agregarEmpleado(laura);
        alfa.agregarEmpleado(carlos);
        beta.agregarEmpleado(laura);
        beta.agregarEmpleado(carlos);

        // 4. Asignación de Junior 1 a Proyecto Alfa
        alfa.agregarEmpleado(ana);

        // 5. Demostración de infracción bloqueada (Ana ya está asignada a Alfa)
        beta.agregarEmpleado(ana);

        // Asignar Junior 2 a Beta
        beta.agregarEmpleado(pablo);

        // 6. Creación e imputación de tareas
        Tarea t1 = new Tarea("T-101", "Modelo de Datos", 10);
        Tarea t2 = new Tarea("T-102", "API Rest Auth", 20);
        Tarea t3 = new Tarea("T-103", "Frontend UI", 15);

        t1.asignarEmpleado(carlos);
        t2.asignarEmpleado(ana);
        t3.asignarEmpleado(laura);

        t1.imputarHoras(10);
        t2.imputarHoras(15);

        alfa.agregarTarea(t1);
        alfa.agregarTarea(t2);
        alfa.agregarTarea(t3);

        // 7. Generación de informes por consola
        alfa.generarInforme();
        beta.generarInforme();

        // 8. Evaluaciones del PM
        laura.evaluarRiesgoProyecto(alfa);
        laura.aprobarPresupuesto(alfa);
    }
}