# DevStudio S.L. – Gestión de proyectos (POO)

Proyecto de Programación Orientada a Objetos en Java. Sirve para gestionar los proyectos, empleados y tareas de la consultora ficticia **DevStudio S.L.**: imputar horas, calcular costes y mostrar por consola el estado de cada proyecto.

## Estructura

```
devstudio-poo/
├── src/
│   ├── app/
│   │   └── Main.java                 → programa de prueba
│   ├── empleados/
│   │   ├── Empleado.java             → clase abstracta (superclase)
│   │   ├── DesarrolladorJunior.java  → solo 1 proyecto a la vez
│   │   ├── DesarrolladorSenior.java  → varios proyectos + plus especialidad
│   │   └── ProjectManager.java       → lidera varios proyectos + plus gestión
│   └── proyectos/
│       ├── EstadoTarea.java          → enum PENDIENTE / EN_PROCESO / FINALIZADA
│       ├── Tarea.java
│       └── ProyectoSoftware.java
└── uml/
    ├── diagrama_inicial.puml         → diseño previo (ingeniería directa)
    ├── diagrama_final.puml           → generado desde el código (ingeniería inversa)
    └── diagrama_clases.png           → imagen del diagrama final
```

## Cómo ejecutarlo

Requisito: Java 11 o superior.

```bash
cd devstudio-poo
javac -encoding UTF-8 -d out src/empleados/*.java src/proyectos/*.java src/app/*.java
java -cp out app.Main
```

También se puede abrir la carpeta en IntelliJ, Eclipse o VS Code y ejecutar `Main.java`.

## Qué hace el `Main`

1. Crea 1 ProjectManager, 1 DesarrolladorSenior y 2 DesarrolladorJunior.
2. Crea los proyectos "Proyecto Alfa" y "Proyecto Beta".
3. Asigna el PM y el Senior a los dos proyectos (asignación múltiple).
4. Asigna el primer Junior al Proyecto Alfa.
5. Intenta asignar ese mismo Junior al Proyecto Beta → el sistema lo bloquea con `[ALERTA SISTEMA]`.
6. Muestra el informe de los dos proyectos con `generarInforme()`.

## Conceptos de POO aplicados

- **Herencia:** Junior, Senior y ProjectManager heredan de `Empleado`.
- **Abstracción:** `Empleado` es abstracta, con `mostrarFicha()` y `puedeAsignarseAProyecto()` abstractos.
- **Polimorfismo:** `Tarea.calcularCosteTarea()` llama a `calcularCosteJornada()` del empleado asignado. El Senior lo sobrescribe para sumar su plus.
- **Encapsulación:** atributos `private`/`protected` con getters y setters.
- **Relaciones:** agregación Proyecto–Empleado, composición Proyecto–Tarea, asociación Tarea–Empleado y Junior–Senior (tutor).

## Diagramas UML

Los archivos `.puml` se pueden abrir con PlantUML (por ejemplo, con el plugin de VS Code o IntelliJ, o en planttext.com) para verlos o exportarlos a PNG.
