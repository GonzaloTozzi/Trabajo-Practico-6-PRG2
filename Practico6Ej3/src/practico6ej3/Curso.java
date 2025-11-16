public class Curso {
    private String codigo;
    private String nombre;
    private Profesor profesor; 

    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.profesor = null; 
    }

    //Asigna/cambia el profesor 
    public void setProfesor(Profesor nuevoProfesor) {
        
        
        if (this.profesor != null && this.profesor != nuevoProfesor) {
            
            this.profesor.getCursos().remove(this); 
        }

       
        this.profesor = nuevoProfesor;

       
        if (nuevoProfesor != null && !nuevoProfesor.getCursos().contains(this)) {
            
            nuevoProfesor.getCursos().add(this); 
        }
    }

    //Muestra codigo, nombre y nombre del profesor.
    public void mostrarInfo() {
        String nombreProfesor = (profesor != null) ? profesor.getNombre() : "Sin asignar";
        System.out.println("--- Curso ---");
        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Profesor: " + nombreProfesor);
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public String getNombre() {
        return nombre;
    }
}