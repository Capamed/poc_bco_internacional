package com.bancointernacional.plataformab2b.events;

import com.bancointernacional.plataformab2b.services.ServicioNotificaciones;
import org.springframework.stereotype.Component;

@Component
public class ConsumidorEventosAcreditacion {
    private final ServicioNotificaciones servicioNotificaciones;
    public ConsumidorEventosAcreditacion(ServicioNotificaciones servicioNotificaciones) {
        this.servicioNotificaciones = servicioNotificaciones;
    }
    public void recibirEvento(String identificadorEvento, String cuentaId, String detalle) {
        // Punto de entrada preparado para conectar la cola real.
        servicioNotificaciones.procesarAcreditacion(identificadorEvento, cuentaId, detalle);
    }
}
