package com.prueba.tarjetas.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class CardCreateRequest {
    @NotBlank
    @Pattern(regexp = "^\\d{16,19}$")
    private String pan;

    @NotBlank
    private String titular;

    @NotBlank
    @Size(min = 10, max = 15)
    private String cedula;

    @NotBlank
    @Pattern(regexp="^\\d{10}$")
    private String telefono;

    @NotBlank
    @Pattern(regexp = "^(CREDITO|DEBITO)$")
    private String tipo;

    public String getPan() {
        return pan;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }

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
