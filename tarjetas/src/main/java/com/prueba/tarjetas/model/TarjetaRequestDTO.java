package com.prueba.tarjetas.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TarjetaRequestDTO {

    @NotBlank
    private String pan;

    @NotBlank
    private String titular;

    @NotBlank
    private String cedula;

    @NotBlank
    private String telefono;

    @NotBlank
    private String tipo;

    // Getters y Setters
    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
