package com.bancointernacional.plataformab2b.persistence.repositories;

import com.bancointernacional.plataformab2b.domain.model.Pago;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class RepositorioPagos {
    private final ConcurrentMap<String, Pago> pagos = new ConcurrentHashMap<>();
    private final ConcurrentMap<String, String> pagosPorClave = new ConcurrentHashMap<>();

    public Optional<Pago> buscarPorId(String id) { return Optional.ofNullable(pagos.get(id)); }
    public Optional<Pago> buscarPorClave(String clave) {
        String id = pagosPorClave.get(clave);
        return id == null ? Optional.empty() : buscarPorId(id);
    }
    public Pago guardar(String clave, Pago pago) {
        pagos.put(pago.getIdentificador(), pago);
        pagosPorClave.put(clave, pago.getIdentificador());
        return pago;
    }
}
