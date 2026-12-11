package com.bancointernacional.plataformab2b.controllers;

import com.bancointernacional.plataformab2b.controllers.dto.*;
import com.bancointernacional.plataformab2b.services.ServicioPagos;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/pagos")
public class ControladorPagos {
    private final ServicioPagos servicioPagos;

    public ControladorPagos(ServicioPagos servicioPagos) {
        this.servicioPagos = servicioPagos;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RespuestaPago crearPago(
            @RequestHeader("Idempotency-Key") String claveIdempotencia,
            @RequestBody SolicitudCrearPago solicitud) {
        return servicioPagos.crearPago(claveIdempotencia, solicitud);
    }

    @PostMapping("/{pagoId}/aprobacion")
    public RespuestaPago aprobarPago(
            @PathVariable String pagoId,
            @RequestBody SolicitudAprobacion solicitud) {
        return servicioPagos.aprobarPago(pagoId, solicitud.aprobadoPor());
    }

    @PostMapping("/{pagoId}/ejecucion")
    public RespuestaPago ejecutarPago(@PathVariable String pagoId) {
        return servicioPagos.ejecutarPago(pagoId);
    }

    @GetMapping("/{pagoId}")
    public RespuestaPago consultarEstado(@PathVariable String pagoId) {
        return servicioPagos.consultarEstado(pagoId);
    }
}
