package com.bancointernacional.plataformab2b.integration.core;

import org.springframework.stereotype.Component;

@Component
public class AdaptadorCoreSoap {
    public ResultadoEjecucionCore ejecutarTransferencia(String pagoId) {
        // SIMULADOR: cambia a TIMEOUT_AMBIGUO para probar el escenario de timeout.
        // Nunca se debe reintentar automáticamente una transferencia ambigua.
        return ResultadoEjecucionCore.TIMEOUT_AMBIGUO;
    }

    public String consultarTransferencia(String cuentaOrigen, String fecha) {
        // Simula la consulta limitada disponible en el Core por cuenta y fecha.
        return "RESULTADO_NO_DETERMINADO";
    }
}
