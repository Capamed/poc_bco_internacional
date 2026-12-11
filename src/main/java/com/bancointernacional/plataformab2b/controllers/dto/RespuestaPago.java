package com.bancointernacional.plataformab2b.controllers.dto;

import com.bancointernacional.plataformab2b.domain.enums.EstadoPago;
import java.math.BigDecimal;
import java.time.Instant;

public record RespuestaPago(
        String identificadorPago,
        String identificadorSolicitud,
        EstadoPago estado,
        BigDecimal importe,
        String moneda,
        Instant creadoEn,
        String mensaje
) {}
