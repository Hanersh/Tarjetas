package com.prueba.tarjetas.model;

public class CardInfoResponse {

    private String panMasked;
    private String titular;
    private String cedula;
    private String telefono;
    private String estado;

    public CardInfoResponse(String panMaked, String titular, String cedula, String telefono, String estado) {
        this.panMasked = panMaked;
        this.titular = titular;
        this.cedula = cedula;
        this.telefono = telefono;
        this.estado = estado;
    }

    public String getPanMaked() {
        return panMasked;
    }

    public void setPanMaked(String panMaked) {
        this.panMasked = panMaked;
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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
