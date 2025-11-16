import java.util.ArrayList;
import java.util.List;

public class Profesor {
    private String id;
    private String nombre;
    private String especialidad;
    // Lista de Cursos que dicta (lado N de la relacion)
    private List<Curso> cursos;

    public Profesor(String id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        // Inicializamos la coleccion de cursos
        this.cursos = new ArrayList<>();
    }

    // Agrega el curso y sincroniza el lado del curso.
    public void agregarCurso(Curso c) {
        // Verificar que el curso no este ya en su lista
        if (!this.cursos.contains(c)) {
            this.cursos.add(c);
            
            if (c.getProfesor() != this) {
                c.setProfesor(this);
            }
        }
    }

    //Quita el curso y sincroniza el lado del curso.
    public void eliminarCurso(Curso c) {
        if (this.cursos.contains(c)) {
            this.cursos.remove(c);
            
            if (c.getProfesor() == this) {
                c.setProfesor(null);
            }
        }
    }

    //Muestra codigos y nombres de los cursos.
    public void listarCursos() {
        System.out.println("Cursos dictados por " + nombre + " (" + cursos.size() + " cursos):");
        if (cursos.isEmpty()) {
            System.out.println("  - Actualmente no dicta ningun curso.");
            return;
        }
        for (Curso c : cursos) {
            System.out.println("  - [" + c.getCodigo() + "] " + c.getNombre());
        }
    }

    //Imprime datos del profesor y cantidad de cursos.
    public void mostrarInfo() {
        System.out.println("--- Profesor ---");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Cantidad de Cursos: " + cursos.size());
    }
    
    // Getters necesarios para la clase Universidad
    public String getId() {
        return id;
    }

    public List<Curso> getCursos() {
        return cursos;
    }
    
    public String getNombre() {
        return nombre;
    }
}