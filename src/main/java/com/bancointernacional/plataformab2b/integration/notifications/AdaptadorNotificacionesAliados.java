package com.bancointernacional.plataformab2b.integration.notifications;

import org.springframework.stereotype.Component;

@Component
public class AdaptadorNotificacionesAliados {
    public void notificar(String cuentaId, String detalle) {
        // Simulación. En la integración real se invocará el webhook del ERP aliado.
    }
}
