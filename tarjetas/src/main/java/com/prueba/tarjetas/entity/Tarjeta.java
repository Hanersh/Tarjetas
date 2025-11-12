package com.prueba.tarjetas.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tarjetas")
public class Tarjeta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 19, unique = true)
    private String pan;

    @Column(length = 25)
    private String panMasked;

    @Column(nullable = false, length = 100)
    private String titular;

    @Column(nullable = false, length = 15)
    private String cedula;

    @Column(nullable = false, length = 10)
    private String telefono;

    @Column(nullable = false, length = 10)
    private String tipo; // CREDITO, DEBITO

    @Column(nullable = false)
    private String estado; // CREADA, ENROLADA, INACTIVA

    @Column(nullable = false)
    private String identificador; // HASH UNICO

    @Column
    private Integer numeroValidacion; // NUMERO ALEATORIO 1-100

    public Tarjeta() {
    }

    public Tarjeta(Long id, String pan, String panMasked, String titular, String cedula, String telefono, String tipo, String estado, String identificador, Integer numeroValidacion) {
        this.id = id;
        this.pan = pan;
        this.panMasked = panMasked;
        this.titular = titular;
        this.cedula = cedula;
        this.telefono = telefono;
        this.tipo = tipo;
        this.estado = estado;
        this.identificador = identificador;
        this.numeroValidacion = numeroValidacion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPan() {
        return pan;
    }

    public void setPan(String pan) {
        this.pan = pan;
    }

    public String getPanMasked() {
        return panMasked;
    }

    public void setPanMasked(String panMasked) {
        this.panMasked = panMasked;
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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getIdentificador() {
        return identificador;
    }

    public void setIdentificador(String identificador) {
        this.identificador = identificador;
    }

    public Integer getNumeroValidacion() {
        return numeroValidacion;
    }

    public void setNumeroValidacion(Integer numeroValidacion) {
        this.numeroValidacion = numeroValidacion;
    }
}