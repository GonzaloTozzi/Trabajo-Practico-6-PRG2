import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nombre; 
    private List<Libro> libros;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
    }

    
    public String getNombre() {
        return nombre;
    }

    public void agregarLibro(String isbn, String titulo, int anioPublicacion, Autor autor) {
        if (buscarLibroPorIsbn(isbn) != null) {
            System.out.println("ERROR: El ISBN " + isbn + " ya existe en la biblioteca.");
            return;
        }
        Libro nuevoLibro = new Libro(isbn, titulo, anioPublicacion, autor);
        libros.add(nuevoLibro);
        System.out.println("Libro '" + titulo + "' agregado a la biblioteca.");
    }

    public void listarLibros() {
        if (libros.isEmpty()) {
            System.out.println("La biblioteca está vacia.");
            return;
        }
        
        System.out.println("\n--- LISTADO DE LIBROS EN: " + getNombre() + " ---"); 
        for (Libro l : libros) {
            l.mostrarInfo();
            System.out.println("------------------------------------");
        }
    }

    public Libro buscarLibroPorIsbn(String isbn) {
        for (Libro l : libros) {
            if (l.getIsbn().equalsIgnoreCase(isbn)) {
                return l;
            }
        }
        return null;
    }

    public boolean eliminarLibro(String isbn) {
        Libro libroAEliminar = buscarLibroPorIsbn(isbn);
        if (libroAEliminar != null) {
            libros.remove(libroAEliminar);
            return true;
        }
        return false;
    }

    public int obtenerCantidadLibros() {
        return libros.size();
    }

    public void filtrarLibrosPorAnio(int anio) {
        System.out.println("\n--- LIBROS PUBLICADOS EN EL AÑO " + anio + " ---");
        boolean encontrado = false;
        for (Libro l : libros) {
            if (l.getAnioPublicacion() == anio) {
                l.mostrarInfo();
                System.out.println("------------------------------------");
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontraron libros publicados en " + anio + ".");
        }
    }

    public void mostrarAutoresDisponibles() {
        if (libros.isEmpty()) {
            System.out.println("La biblioteca no tiene libros registrados.");
            return;
        }
        
        List<Autor> autoresUnicos = new ArrayList<>();

        for (Libro l : libros) {
            Autor autorActual = l.getAutor();
            boolean yaExiste = false;
            
            for (Autor a : autoresUnicos) {
                if (a.getId().equals(autorActual.getId())) { 
                    yaExiste = true;
                    break;
                }
            }

            if (!yaExiste) {
                autoresUnicos.add(autorActual);
            }
        }

        System.out.println("\n--- AUTORES DISPONIBLES EN LA BIBLIOTECA (" + autoresUnicos.size() + ") ---");
        for (Autor a : autoresUnicos) {
            a.mostrarInfo();
            System.out.println("------------------------------------");
        }
    }
}