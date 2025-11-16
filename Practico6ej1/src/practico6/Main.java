/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practico6;

/**
 *
 * @author Gonzalo
 */
public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

   
        System.out.println("----- Tarea 1: Creacion de productos -----");
        inventario.agregarProducto(new Producto("P001", "Pan", 1500.0, 50, CategoriaProducto.ALIMENTOS));
        inventario.agregarProducto(new Producto("P002", "Smart TV", 250000.0, 10, CategoriaProducto.ELECTRONICA));
        inventario.agregarProducto(new Producto("P003", "Remera Algodon", 2500.0, 150, CategoriaProducto.ROPA));
        inventario.agregarProducto(new Producto("P004", "Licuadora", 15000.0, 30, CategoriaProducto.HOGAR));
        inventario.agregarProducto(new Producto("P005", "Galletitas Dulces", 800.0, 80, CategoriaProducto.ALIMENTOS));
        System.out.println("\n----------------------------------------");


        
        inventario.listarProductos(); 
        
       
        System.out.println("\n----- Tarea 3: Buscar producto por ID (P002) -----");
        Producto buscado = inventario.buscarProductoPorId("P002");
        if (buscado != null) {
            buscado.mostrarInfo();
        } else {
            System.out.println("Producto no encontrado.");
        }
        System.out.println("\n----------------------------------------");


       
        inventario.filtrarPorCategoria(CategoriaProducto.ROPA);
        
        
       
        System.out.println("\n----- Tarea 5: Eliminar producto P004 -----");
        if (inventario.eliminarProducto("P004")) {
            System.out.println("Producto P004 eliminado con éxito.");
        } else {
            System.out.println("No se pudo eliminar el producto P004.");
        }
        inventario.listarProductos(); 
        
        
       
        System.out.println("\n----- Tarea 6: Actualizar stock de P001 a 75 -----");
        inventario.actualizarStock("P001", 75);
        inventario.buscarProductoPorId("P001").mostrarInfo(); 
        System.out.println("\n----------------------------------------");


     
        System.out.println("\n----- Tarea 7: Total de Stock -----");
        System.out.println("Stock total en inventario: " + inventario.obtenerTotalStock()); 
        System.out.println("----------------------------------------");


       
        System.out.println("\n----- Tarea 8: Producto con Mayor Stock -----");
        Producto mayor = inventario.obtenerProductoConMayorStock();
        if (mayor != null) {
            System.out.println("El producto con mayor stock es:");
            mayor.mostrarInfo();
        }
        System.out.println("----------------------------------------");


        
        inventario.filtrarProductosPorPrecio(1000.0, 3000.0);
        
        
        
        inventario.mostrarCategoriasDisponibles();
    }
}
