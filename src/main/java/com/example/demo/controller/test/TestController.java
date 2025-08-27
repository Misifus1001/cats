package com.example.demo.controller.test;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class TestController {

    @GetMapping("/public/saludar")
    public String saludar() {
        return "Hola :)";
    }

    @GetMapping("/protegida/hello")
    public String holaConSeguridadJaja() {
        return "Hola esta cosa tiene seguridad ('-')";
    }
    
}