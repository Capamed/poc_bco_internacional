package com.bancointernacional.plataformab2b.controllers;

import com.bancointernacional.plataformab2b.services.ServicioConsultas;
import com.bancointernacional.plataformab2b.controllers.dto.RespuestaSaldo;
import com.bancointernacional.plataformab2b.controllers.dto.RespuestaMovimientos;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/v1/cuentas")
public class ControladorConsultas {
    private final ServicioConsultas servicioConsultas;

    public ControladorConsultas(ServicioConsultas servicioConsultas) {
        this.servicioConsultas = servicioConsultas;
    }

    @GetMapping("/{cuentaId}/saldo")
    public RespuestaSaldo consultarSaldo(@PathVariable String cuentaId) {
        return servicioConsultas.consultarSaldo(cuentaId);
    }

    @GetMapping("/{cuentaId}/movimientos")
    public RespuestaMovimientos consultarMovimientos(
            @PathVariable String cuentaId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
            @RequestParam(defaultValue = "1") int pagina,
            @RequestParam(defaultValue = "50") int tamanoPagina) {
        return servicioConsultas.consultarMovimientos(cuentaId, desde, hasta, pagina, tamanoPagina);
    }
}
