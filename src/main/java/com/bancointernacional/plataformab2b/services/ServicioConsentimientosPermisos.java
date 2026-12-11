package com.bancointernacional.plataformab2b.services;

import org.springframework.stereotype.Service;

@Service
public class ServicioConsentimientosPermisos {
    public void validarPermisoConsulta(String cliente, String cuenta) {
        // TODO: validar consentimiento vigente y alcance autorizado.
    }
    public void validarPermisoPago(String cliente, String cuenta) {
        // TODO: validar consentimiento vigente y permiso para iniciar pagos.
    }
}
