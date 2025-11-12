package com.prueba.tarjetas.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TarjetaController {

    @GetMapping("/tarjetas/test")
    public String testEndpoint(){
        return "Servidor funcionando correctamente";
    }
}
