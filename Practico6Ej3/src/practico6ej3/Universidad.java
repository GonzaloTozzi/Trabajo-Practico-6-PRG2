import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private String nombre;
    private List<Profesor> profesores;
    private List<Curso> cursos;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.profesores = new ArrayList<>();
        this.cursos = new ArrayList<>();
    }

    //Agregar Profesor
    public void agregarProfesor(Profesor p) {
        this.profesores.add(p);
    }

    //Agregar Curso
    public void agregarCurso(Curso c) {
        this.cursos.add(c);
    }

    //Buscar Profesor Por Id
    public Profesor buscarProfesorPorId(String id) {
        for (Profesor p : profesores) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    //Buscar Curso Por Codigo
    public Curso buscarCursoPorCodigo(String codigo) {
        for (Curso c : cursos) {
            if (c.getCodigo().equalsIgnoreCase(codigo)) {
                return c;
            }
        }
        return null;
    }

    //Asigna Profesor A Curso 
    public boolean asignarProfesorACurso(String codigoCurso, String idProfesor) {
        Curso curso = buscarCursoPorCodigo(codigoCurso);
        Profesor profesor = buscarProfesorPorId(idProfesor);

        if (curso != null && profesor != null) {
          
            curso.setProfesor(profesor); 
            System.out.println("ASIGNACION EXITOSA: " + profesor.getNombre() + " asignado a " + curso.getNombre());
            return true;
        } else {
            System.out.println("ERROR: Curso o Profesor no encontrado para la asignacion.");
            return false;
        }
    }
    
    // Listar Profesores
    public void listarProfesores() {
        System.out.println("\n--- PROFESORES DE " + nombre.toUpperCase() + " ---");
        for (Profesor p : profesores) {
            p.mostrarInfo();
            p.listarCursos();
            System.out.println("---------------------------");
        }
    }

    //Listar Cursos
    public void listarCursos() {
        System.out.println("\n--- CURSOS DE " + nombre.toUpperCase() + " ---");
        for (Curso c : cursos) {
            c.mostrarInfo();
            System.out.println("---------------------------");
        }
    }

    //Eliminar Curso 
    public boolean eliminarCurso(String codigo) {
        Curso cursoAEliminar = buscarCursoPorCodigo(codigo);
        if (cursoAEliminar != null) {            
            if (cursoAEliminar.getProfesor() != null) {
                 System.out.println("INFO: Rompiendo relacion con el profesor antes de eliminar el curso " + codigo);                 
                 cursoAEliminar.setProfesor(null); 
            }
            
            //Eliminar el curso de la lista de la universidad
            cursos.remove(cursoAEliminar);
            System.out.println("CURSO ELIMINADO: " + codigo);
            return true;
        }
        return false;
    }

    //eliminar Profesor (Antes de remover, dejar null los cursos que tenia)
    public boolean eliminarProfesor(String id) {
        Profesor profesorAEliminar = buscarProfesorPorId(id);
        if (profesorAEliminar != null) {
            System.out.println("INFO: Desasignando cursos del profesor " + profesorAEliminar.getNombre() + " antes de removerlo.");
            
           
            List<Curso> cursosDictados = new ArrayList<>(profesorAEliminar.getCursos());
            for (Curso c : cursosDictados) {
                
                c.setProfesor(null); 
            }
            
           
            profesores.remove(profesorAEliminar);
            System.out.println("PROFESOR ELIMINADO: " + profesorAEliminar.getNombre());
            return true;
        }
        return false;
    }
}
