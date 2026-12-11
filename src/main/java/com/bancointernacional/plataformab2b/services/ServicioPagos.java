package com.bancointernacional.plataformab2b.services;

import com.bancointernacional.plataformab2b.controllers.dto.*;
import com.bancointernacional.plataformab2b.domain.enums.EstadoPago;
import com.bancointernacional.plataformab2b.domain.model.Pago;
import com.bancointernacional.plataformab2b.integration.core.*;
import com.bancointernacional.plataformab2b.persistence.repositories.RepositorioPagos;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class ServicioPagos {
    private static final BigDecimal LIMITE_DOBLE_APROBACION = new BigDecimal("10000.00");
    private final RepositorioPagos repositorio;
    private final ServicioAprobaciones servicioAprobaciones;
    private final ServicioConsentimientosPermisos servicioPermisos;
    private final AdaptadorCoreSoap adaptadorCore;

    public ServicioPagos(RepositorioPagos repositorio,
                         ServicioAprobaciones servicioAprobaciones,
                         ServicioConsentimientosPermisos servicioPermisos,
                         AdaptadorCoreSoap adaptadorCore) {
        this.repositorio = repositorio;
        this.servicioAprobaciones = servicioAprobaciones;
        this.servicioPermisos = servicioPermisos;
        this.adaptadorCore = adaptadorCore;
    }

    public RespuestaPago crearPago(String clave, SolicitudCrearPago solicitud) {
        if (clave == null || clave.isBlank()) throw new IllegalArgumentException("Se requiere Idempotency-Key.");
        var existente = repositorio.buscarPorClave(clave);
        if (existente.isPresent()) return convertir(existente.get());

        servicioPermisos.validarPermisoPago(solicitud.creadoPor(), solicitud.cuentaOrigen());
        if (solicitud.importe() == null || solicitud.importe().compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("El importe debe ser mayor que cero.");

        Pago pago = new Pago(UUID.randomUUID().toString(), solicitud.identificadorSolicitud(),
                solicitud.cuentaOrigen(), solicitud.cuentaDestino(), solicitud.importe(),
                solicitud.moneda(), solicitud.creadoPor());

        // Para pagos hasta USD 10.000 se conserva aprobación pendiente en este arquetipo:
        // la regla exacta de firma debe confirmarse con las políticas del banco.
        repositorio.guardar(clave, pago);
        return convertir(pago);
    }

    public RespuestaPago aprobarPago(String pagoId, String aprobador) {
        Pago pago = obtener(pagoId);
        servicioAprobaciones.aprobar(pago, aprobador);
        return convertir(pago);
    }

    public RespuestaPago ejecutarPago(String pagoId) {
        Pago pago = obtener(pagoId);
        if (pago.getEstado() != EstadoPago.APROBADO)
            throw new IllegalStateException("El pago debe estar aprobado antes de ejecutarse.");

        pago.cambiarEstado(EstadoPago.EN_PROCESO);
        ResultadoEjecucionCore resultado = adaptadorCore.ejecutarTransferencia(pagoId);
        if (resultado == ResultadoEjecucionCore.TIMEOUT_AMBIGUO) {
            pago.cambiarEstado(EstadoPago.DESCONOCIDO);
            // No repetir automáticamente. Requiere conciliación/consulta operativa.
        } else {
            pago.cambiarEstado(EstadoPago.CONFIRMADO);
        }
        return convertir(pago);
    }

    public RespuestaPago consultarEstado(String pagoId) {
        return convertir(obtener(pagoId));
    }

    private Pago obtener(String id) {
        return repositorio.buscarPorId(id).orElseThrow(() -> new IllegalArgumentException("Pago no encontrado."));
    }

    private RespuestaPago convertir(Pago p) {
        return new RespuestaPago(p.getIdentificador(), p.getIdentificadorSolicitud(),
                p.getEstado(), p.getImporte(), p.getMoneda(), p.getCreadoEn(),
                "Estado actual: " + p.getEstado());
    }
}
