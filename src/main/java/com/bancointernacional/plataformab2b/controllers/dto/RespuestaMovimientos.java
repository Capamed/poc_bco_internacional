package com.bancointernacional.plataformab2b.controllers.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record RespuestaMovimientos(
        String cuentaId,
        LocalDate desde,
        LocalDate hasta,
        int pagina,
        int tamanoPagina,
        boolean hayPaginaSiguiente,
        List<Movimiento> movimientos
) {
    public record Movimiento(LocalDate fecha, String secuencia, BigDecimal importe,
                             String moneda, String descripcion) {}
}
