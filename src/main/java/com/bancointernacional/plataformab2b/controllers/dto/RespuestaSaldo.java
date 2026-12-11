package com.bancointernacional.plataformab2b.controllers.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record RespuestaSaldo(
        String cuentaId,
        String moneda,
        BigDecimal saldoContable,
        BigDecimal saldoDisponible,
        Instant actualizadoEn,
        EstadoSaldo estadoSaldo
) {
    public enum EstadoSaldo { PROVISIONAL, DEFINITIVO }
}
