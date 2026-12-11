package com.bancointernacional.plataformab2b.services;

import com.bancointernacional.plataformab2b.domain.model.Pago;
import org.springframework.stereotype.Service;

@Service
public class ServicioAprobaciones {
    public void aprobar(Pago pago, String aprobador) {
        pago.aprobar(aprobador);
    }
}
