/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practico6;

/**
 *
 * @author Gonzalo
 */
public class Producto {
    private String id; 
    private String nombre; 
    private double precio; 
    private int cantidad; 
    private CategoriaProducto categoria; 

    // Constructor
    public Producto(String id, String nombre, double precio, int cantidad, CategoriaProducto categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    
    public void mostrarInfo() {
        System.out.println("--- Producto ---");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock: " + cantidad);
        System.out.println("Categoria: " + categoria.name() + " (" + categoria.getDescripcion() + ")");
    }

    // --- Getters y Setters  ---

    public String getId() {
        return id;
    }

    public int getCantidad() {
        return cantidad;
    }

    
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public CategoriaProducto getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public String getNombre() {
        return nombre;
    }
    
    
}
