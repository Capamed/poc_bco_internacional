package com.bancointernacional.plataformab2b.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class ControladorSalud {
    @GetMapping("/salud")
    public Map<String, String> verificarSalud() {
        return Map.of("estado", "OK", "aplicacion", "plataformab2b");
    }
}
