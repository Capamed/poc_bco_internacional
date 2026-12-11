package com.bancointernacional.plataformab2b.services;

import com.bancointernacional.plataformab2b.controllers.dto.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Service
public class ServicioConsultas {
    public RespuestaSaldo consultarSaldo(String cuentaId) {
        // Respuesta simulada. Luego se reemplaza por el adaptador SOAP.
        return new RespuestaSaldo(cuentaId, "USD",
                new BigDecimal("15000.75"), new BigDecimal("12500.75"),
                Instant.now(), RespuestaSaldo.EstadoSaldo.PROVISIONAL);
    }

    public RespuestaMovimientos consultarMovimientos(
            String cuentaId, LocalDate desde, LocalDate hasta, int pagina, int tamanoPagina) {
        if (desde.isAfter(hasta)) throw new IllegalArgumentException("La fecha desde no puede superar la fecha hasta.");
        if (pagina < 1) throw new IllegalArgumentException("La página debe ser mayor o igual a 1.");
        if (tamanoPagina < 1 || tamanoPagina > 50) throw new IllegalArgumentException("El tamaño de página debe estar entre 1 y 50.");

        List<RespuestaMovimientos.Movimiento> datos = List.of(
                new RespuestaMovimientos.Movimiento(hasta, "0002",
                        new BigDecimal("-125.50"), "USD", "Pago a proveedor"),
                new RespuestaMovimientos.Movimiento(desde, "0001",
                        new BigDecimal("500.00"), "USD", "Acreditación recibida")
        );
        List<RespuestaMovimientos.Movimiento> filtrados = datos.stream()
                .filter(m -> !m.fecha().isBefore(desde) && !m.fecha().isAfter(hasta))
                .sorted((a,b) -> b.fecha().compareTo(a.fecha())).toList();
        int inicio = Math.min((pagina - 1) * tamanoPagina, filtrados.size());
        int fin = Math.min(inicio + tamanoPagina, filtrados.size());
        return new RespuestaMovimientos(cuentaId, desde, hasta, pagina, tamanoPagina,
                fin < filtrados.size(), filtrados.subList(inicio, fin));
    }
}
