
package com.bancointernacional.plataformab2b.domain.model;

import com.bancointernacional.plataformab2b.domain.enums.EstadoPago;
import java.math.BigDecimal;
import java.time.Instant;

public class Pago {

    private final String identificador;
    private final String identificadorSolicitud;
    private final String cuentaOrigen;
    private final String cuentaDestino;
    private final BigDecimal importe;
    private final String moneda;
    private final String concepto;
    private final String creadoPor;

    private EstadoPago estado;
    private String aprobadoPor;
    private final Instant creadoEn;

    public Pago(String identificador, String identificadorSolicitud,
                String cuentaOrigen, String cuentaDestino,
                BigDecimal importe, String moneda,
                String concepto, String creadoPor) {

        this.identificador = identificador;
        this.identificadorSolicitud = identificadorSolicitud;
        this.cuentaOrigen = cuentaOrigen;
        this.cuentaDestino = cuentaDestino;
        this.importe = importe;
        this.moneda = moneda;
        this.concepto = concepto;
        this.creadoPor = creadoPor;
        this.estado = EstadoPago.PENDIENTE_APROBACION;
        this.creadoEn = Instant.now();
    }

    public String getIdentificador() { return identificador; }
    public String getIdentificadorSolicitud() { return identificadorSolicitud; }
    public String getCuentaOrigen() { return cuentaOrigen; }
    public String getCuentaDestino() { return cuentaDestino; }
    public BigDecimal getImporte() { return importe; }
    public String getMoneda() { return moneda; }
    public String getConcepto() { return concepto; }
    public String getCreadoPor() { return creadoPor; }
    public EstadoPago getEstado() { return estado; }
    public String getAprobadoPor() { return aprobadoPor; }
    public Instant getCreadoEn() { return creadoEn; }

    public void aprobar(String usuario) {
        if (usuario == null || usuario.isBlank())
            throw new IllegalArgumentException("Debe identificarse al aprobador.");

        if (usuario.equals(creadoPor))
            throw new IllegalArgumentException("El creador no puede aprobar su propio pago.");

        if (estado != EstadoPago.PENDIENTE_APROBACION)
            throw new IllegalStateException("El pago no está pendiente de aprobación.");

        aprobadoPor = usuario;
        estado = EstadoPago.APROBADO;
    }

    public void cambiarEstado(EstadoPago nuevoEstado) {
        estado = nuevoEstado;
    }
}
