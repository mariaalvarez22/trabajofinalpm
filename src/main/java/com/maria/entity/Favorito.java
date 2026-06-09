package com.maria.entity;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "favoritos")
@IdClass(FavoritoId.class) // Usamos la clase auxiliar que creamos arriba
public class Favorito implements Serializable {

    @Id
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario; 

    @Id
    @ManyToOne
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    public Favorito() {}

    public Favorito(Usuario usuario, Producto producto) {
        this.usuario = usuario;
        this.producto = producto;
    }

    // Getters y Setters (Eliminamos el ID, ya no existe)
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
}