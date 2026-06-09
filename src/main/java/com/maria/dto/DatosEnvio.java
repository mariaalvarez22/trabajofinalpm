package com.maria.dto;

public class DatosEnvio {
    private String nombreEnvio;
    private String direccionEnvio;
    private String telefonoEnvio;

    // Constructor vacío (necesario para Spring)
    public DatosEnvio() {}

    // Getters y Setters
    public String getNombreEnvio() { return nombreEnvio; }
    public void setNombreEnvio(String nombreEnvio) { this.nombreEnvio = nombreEnvio; }

    public String getDireccionEnvio() { return direccionEnvio; }
    public void setDireccionEnvio(String direccionEnvio) { this.direccionEnvio = direccionEnvio; }

    public String getTelefonoEnvio() { return telefonoEnvio; }
    public void setTelefonoEnvio(String telefonoEnvio) { this.telefonoEnvio = telefonoEnvio; }
}