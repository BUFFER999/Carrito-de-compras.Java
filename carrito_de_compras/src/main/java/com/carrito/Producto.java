package com.carrito;

public class Producto {
    private String nombre;
    private double precio;
    private int cantidad;

    // Constructor vacío
    public Producto() {}

    // Constructor con parámetros
    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) {
        if (precio > 0) {
            this.precio = precio;
        } else {
            System.out.println("El precio debe ser mayor a 0");
        }
    }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    // Método para mostrar detalle del producto
    public String mostrarDetalle() {
        return nombre + " | Precio: $" + precio + " | Cantidad: " + cantidad + " | Subtotal: $" + (precio * cantidad);
    }
}