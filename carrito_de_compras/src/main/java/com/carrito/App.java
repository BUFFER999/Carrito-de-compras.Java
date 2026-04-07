package com.carrito;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        // 1. Creamos los productos
        Producto p1 = new Producto("Monitor Gamer", 850000, 1);
        
        Producto p2 = new Producto();
        p2.setNombre("Teclado Mecánico");
        p2.setPrecio(120000);
        p2.setCantidad(2);

        // 2. Creamos el Carrito de Compras (ArrayList)
        ArrayList<Producto> carrito = new ArrayList<>();
        carrito.add(p1);
        carrito.add(p2);

        // 3. Mostramos el resumen de la compra
        System.out.println("========== TU CARRITO DE COMPRAS ==========");
        double totalCompra = 0;

        for (Producto p : carrito) {
            System.out.println(p.mostrarDetalle());
            totalCompra += (p.getPrecio() * p.getCantidad());
        }

        System.out.println("===========================================");
        System.out.println("TOTAL A PAGAR: $" + totalCompra);
        System.out.println("===========================================");
    }
}