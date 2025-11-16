/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico6;

/**
 *
 * @author Gonzalo
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Collections; 

public class Inventario {
 
    private final List<Producto> productos; 

    public Inventario() {
        this.productos = new ArrayList<>();
    }

   
    public void agregarProducto(Producto p) {
     
        if (buscarProductoPorId(p.getId()) != null) {
            System.out.println("ERROR: Ya existe un producto con el ID " + p.getId());
            return;
        }
        productos.add(p);
        System.out.println("Producto '" + p.getNombre() + "' agregado al inventario.");
    }

    
    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("El inventario está vacio.");
            return;
        }
        System.out.println("\n--- LISTADO COMPLETO DEL INVENTARIO ---");
      
        for (Producto p : productos) { 
            p.mostrarInfo();
            System.out.println("---------------------------");
        }
    }

   
    public Producto buscarProductoPorId(String id) {
       
        for (Producto p : productos) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null; // Retorna null si no se encuentra
    }

  
    public boolean eliminarProducto(String id) {
        Producto p = buscarProductoPorId(id);
        if (p != null) {
            productos.remove(p);
            return true;
        }
        return false;
    }

    
    public boolean actualizarStock(String id, int nuevaCantidad) {
        Producto p = buscarProductoPorId(id);
        if (p != null) {
            p.setCantidad(nuevaCantidad);
            return true;
        }
        return false;
    }

    
    public void filtrarPorCategoria(CategoriaProducto categoria) {
        System.out.println("\n--- PRODUCTOS EN CATEGORIA: " + categoria.name() + " ---");
        boolean encontrado = false;
        for (Producto p : productos) {
            if (p.getCategoria() == categoria) {
                p.mostrarInfo();
                System.out.println("---------------------------");
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No hay productos en la categoria " + categoria.name());
        }
    }

    
    public int obtenerTotalStock() {
        int total = 0;
        for (Producto p : productos) {
            total += p.getCantidad();
        }
        return total;
    }

    
    public Producto obtenerProductoConMayorStock() {
        if (productos.isEmpty()) {
            return null;
        }

        Producto mayorStock = productos.get(0);
        for (Producto p : productos) {
            if (p.getCantidad() > mayorStock.getCantidad()) {
                mayorStock = p;
            }
        }
        return mayorStock;
    }

    
    public void filtrarProductosPorPrecio(double min, double max) {
        System.out.println("\n--- PRODUCTOS CON PRECIO ENTRE $" + min + " y $" + max + " ---");
        boolean encontrado = false;
        for (Producto p : productos) {
            if (p.getPrecio() >= min && p.getPrecio() <= max) {
                p.mostrarInfo();
                System.out.println("---------------------------");
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No hay productos en ese rango de precios.");
        }
    }

    
    public void mostrarCategoriasDisponibles() {
        System.out.println("\n--- CATEGORIAS DISPONIBLES ---");
        for (CategoriaProducto cat : CategoriaProducto.values()) {
            System.out.println("- " + cat.name() + ": " + cat.getDescripcion());
        }
    }
}
