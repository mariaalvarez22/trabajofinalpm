package com.maria.entity;

public enum EstadoPedido {
    PENDIENTE("Pendiente"),
    PREPARACION("En preparación"),
    ENVIADO("Enviado");

    private final String descripcion;

    EstadoPedido(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}