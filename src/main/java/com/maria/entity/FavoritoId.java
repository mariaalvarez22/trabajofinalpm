package com.maria.entity;

import java.io.Serializable;
import java.util.Objects;

public class FavoritoId implements Serializable {
    private Long usuario;
    private Long producto;

    public FavoritoId() {}

    public FavoritoId(Long usuario, Long producto) {
        this.usuario = usuario;
        this.producto = producto;
    }

    // Es obligatorio implementar equals y hashCode para claves compuestas
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FavoritoId that = (FavoritoId) o;
        return Objects.equals(usuario, that.usuario) && Objects.equals(producto, that.producto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(usuario, producto);
    }
}