package com.bancointernacional.plataformab2b.services;

import com.bancointernacional.plataformab2b.integration.notifications.AdaptadorNotificacionesAliados;
import org.springframework.stereotype.Service;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ServicioNotificaciones {
        private final AdaptadorNotificacionesAliados adaptador;
    private final Set<String> eventosProcesados = ConcurrentHashMap.newKeySet();

    public ServicioNotificaciones(AdaptadorNotificacionesAliados adaptador) {
        this.adaptador = adaptador;
    }

    public void procesarAcreditacion(String eventoId, String cuentaId, String detalle) {
        if (eventoId == null || eventoId.isBlank()) {
            throw new IllegalArgumentException("El evento debe tener identificador para deduplicación.");
        }
        if (eventosProcesados.add(eventoId)) {
            adaptador.notificar(cuentaId, detalle);
        }
    }
}
