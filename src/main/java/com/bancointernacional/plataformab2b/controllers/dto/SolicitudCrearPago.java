package com.bancointernacional.plataformab2b.controllers.dto;

import java.math.BigDecimal;

public record SolicitudCrearPago(
        String identificadorSolicitud,
        String cuentaOrigen,
        String cuentaDestino,
        BigDecimal importe,
        String moneda,
        String concepto,
        String creadoPor
) {}
