package com.maria.model;

import com.maria.entity.Producto;

public class ItemCarrito {

    private Producto producto;
    private int cantidad;

    // Constructor con parámetros (el que ya tienes)
    public ItemCarrito(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    // Constructor vacío (Añádelo para evitar errores de Spring/Thymeleaf)
    public ItemCarrito() {
    }

    public Producto getProducto() { 
        return producto; 
    }
    
    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getCantidad() { 
        return cantidad; 
    }

    public void setCantidad(int cantidad) { 
        this.cantidad = cantidad; 
    }

    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }
}