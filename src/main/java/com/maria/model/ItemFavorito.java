package com.maria.model;

import com.maria.entity.Producto;
import java.io.Serializable;

public class ItemFavorito implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Producto producto;

    public ItemFavorito() {}

    public ItemFavorito(Producto producto) {
        this.producto = producto;
    }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
}
