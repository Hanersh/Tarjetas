package com.prueba.tarjetas.model;

import jakarta.persistence.criteria.CriteriaBuilder;

public class CardResponse {

    private String code;
    private String message;
    private Integer validationNumber;
    private String panMasked;
    private String identifier;

    public CardResponse() {
    }

    public CardResponse(String code, String message, Integer validationNumber, String panMasked, String identifier) {
        this.code = code;
        this.message = message;
        this.validationNumber = validationNumber;
        this.panMasked = panMasked;
        this.identifier = identifier;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Integer getValidationNumber() {
        return validationNumber;
    }

    public void setValidationNumber(Integer validationNumber) {
        this.validationNumber = validationNumber;
    }

    public String getPanMasked() {
        return panMasked;
    }

    public void setPanMasked(String panMasked) {
        this.panMasked = panMasked;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }
}
