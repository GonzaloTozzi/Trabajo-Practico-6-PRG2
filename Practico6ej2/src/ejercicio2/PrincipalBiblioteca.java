public class PrincipalBiblioteca {
    public static void main(String[] args) {
        
        // 1. Creamos una biblioteca. 
        Biblioteca miBiblioteca = new Biblioteca("Biblioteca Central UTN");
        System.out.println("--- Tarea 1: Biblioteca Creada ---");
        System.out.println("Nombre de la biblioteca: " + miBiblioteca.getNombre());
        
        // 2. Crear al menos tres autores 
        Autor autorA = new Autor("A001", "Gabriel García Márquez", "Colombiana");
        Autor autorB = new Autor("A002", "Jane Austen", "Británica");
        Autor autorC = new Autor("A003", "Jorge Luis Borges", "Argentina");
        
        System.out.println("\n--- Tarea 2: Autores Creados ---");
        autorA.mostrarInfo();
        autorB.mostrarInfo();
        autorC.mostrarInfo();

        // 3. Agregar 5 libros asociados a alguno de los Autores a la biblioteca. 
        System.out.println("\n--- Tarea 3: Agregando 5 Libros ---");
        miBiblioteca.agregarLibro("978-A-1", "Cien años de soledad", 1967, autorA);
        miBiblioteca.agregarLibro("978-B-2", "Orgullo y prejuicio", 1813, autorB);
        miBiblioteca.agregarLibro("978-C-3", "Ficciones", 1944, autorC);
        miBiblioteca.agregarLibro("978-A-4", "El amor en los tiempos del cólera", 1985, autorA);
        miBiblioteca.agregarLibro("978-B-5", "Emma", 1815, autorB);
        
        // 4. Listar todos los libros con su información y la del autor. 
        miBiblioteca.listarLibros();

        // 5. Buscar un libro por su ISBN y mostrar su información. 
        System.out.println("\n--- Tarea 5: Buscando libro por ISBN (978-C-3) ---");
        Libro libroBuscado = miBiblioteca.buscarLibroPorIsbn("978-C-3");
        if (libroBuscado != null) {
            libroBuscado.mostrarInfo();
        } else {
            System.out.println("Libro no encontrado.");
        }

        // 6. Filtrar y mostrar los libros publicados en un año específico 
        miBiblioteca.filtrarLibrosPorAnio(1813);

        // 7. Eliminar un libro por su ISBN (Ej: 978-B-5) y listar los libros restantes. 
        System.out.println("\n--- Tarea 7: Eliminando libro 978-B-5 ---");
        if (miBiblioteca.eliminarLibro("978-B-5")) {
            System.out.println("Libro 978-B-5 eliminado con éxito.");
        } else {
             System.out.println("No se pudo eliminar el libro 978-B-5.");
        }
        miBiblioteca.listarLibros();

        // 8. Mostrar la cantidad total de libros en la biblioteca. 
        System.out.println("\n--- Tarea 8: Cantidad total de libros ---");
        System.out.println("Total de libros en la biblioteca: " + miBiblioteca.obtenerCantidadLibros());

        // 9. Listar todos los autores de los libros disponibles en la biblioteca. 
        miBiblioteca.mostrarAutoresDisponibles();
    }
}