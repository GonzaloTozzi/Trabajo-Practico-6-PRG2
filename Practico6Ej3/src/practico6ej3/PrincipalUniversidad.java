public class PrincipalUniversidad {
    public static void main(String[] args) {
        Universidad utn = new Universidad("UTN - FRC");

        // 1. Crear 3 profesores y 5 cursos.
        Profesor p1 = new Profesor("P101", "Dr. Ramirez", "Programacion Avanzada");
        Profesor p2 = new Profesor("P102", "Ing. Perez", "Sistemas Operativos");
        Profesor p3 = new Profesor("P103", "Lic. Gomez", "Bases de Datos");

        Curso c1 = new Curso("C201", "Algoritmos y Estructuras");
        Curso c2 = new Curso("C202", "Programacion II");
        Curso c3 = new Curso("C203", "Redes de Datos");
        Curso c4 = new Curso("C204", "Ingenieria de Software");
        Curso c5 = new Curso("C205", "Calculo Superior");
        
        System.out.println("--- Tareas 1 y 2: Creacion y Agregado ---");
        // 2. Agregar profesores y cursos a la universidad.
        utn.agregarProfesor(p1);
        utn.agregarProfesor(p2);
        utn.agregarProfesor(p3);
        utn.agregarCurso(c1);
        utn.agregarCurso(c2);
        utn.agregarCurso(c3);
        utn.agregarCurso(c4);
        utn.agregarCurso(c5);

        // 3. Asignar profesores a cursos usando asignarProfesorACurso(...).
        System.out.println("\n--- Tarea 3: Asignacion Inicial ---");
        utn.asignarProfesorACurso("C201", "P101"); // Dr. Ramirez -> C201
        utn.asignarProfesorACurso("C202", "P101"); // Dr. Ramirez -> C202
        utn.asignarProfesorACurso("C203", "P102"); // Ing. Perez -> C203
        utn.asignarProfesorACurso("C204", "P102"); // Ing. Perez -> C204
        
        // C5 queda sin asignar inicialmente

        // 4. Listar cursos con su profesor y profesores con sus cursos.
        System.out.println("\n--- Tarea 4: Listado y Verificacion de Sincronizacion ---");
        utn.listarCursos();
        utn.listarProfesores();

        // 5. Cambiar el profesor de un curso y verificar que ambos lados quedan sincronizados.
        System.out.println("\n--- Tarea 5: Cambio de Profesor (C202 de P101 a P103) ---");
        utn.asignarProfesorACurso("C202", "P103"); // Lic. Gomez -> C202 (Ramirez pierde el curso)
        
        System.out.println("\n--- Verificacion despues del cambio ---");
        utn.buscarProfesorPorId("P101").listarCursos(); // Ramirez debe tener solo C201
        utn.buscarProfesorPorId("P103").listarCursos(); // Gomez debe tener C202
        c2.mostrarInfo(); // C202 debe mostrar a Lic. Gomez

        // 6. Remover un curso y confirmar que ya no aparece en la lista del profesor.
        System.out.println("\n--- Tarea 6: Remover Curso C203 (Dictado por P102) ---");
        utn.eliminarCurso("C203"); 
        utn.buscarProfesorPorId("P102").listarCursos(); // Perez debe tener solo C204

        // 7. Remover un profesor y dejar profesor = null en los cursos que dictaba.
        System.out.println("\n--- Tarea 7: Remover Profesor P103 (Dicta C202) ---");
        utn.eliminarProfesor("P103");
        utn.listarProfesores();
        utn.buscarCursoPorCodigo("C202").mostrarInfo(); // C202 debe quedar sin asignar

        // 8. Mostrar un reporte: cantidad de cursos por profesor (incluido en listarProfesores).
        System.out.println("\n--- Tarea 8: Reporte de Cursos por Profesor (Final) ---");
        utn.listarProfesores();
        
        // Verificacion de cursos sin asignar
        System.out.println("\n--- Cursos sin asignar: C202 (por eliminacion) y C205 (por inicio) ---");
        utn.buscarCursoPorCodigo("C202").mostrarInfo();
        utn.buscarCursoPorCodigo("C205").mostrarInfo();
    }
}