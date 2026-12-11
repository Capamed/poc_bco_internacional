# Plataforma B2B – Arquetipo de Integración

## 1. Objetivo
Arquetipo de referencia para exponer capacidades bancarias a ERPs aliados:
consulta de saldos y movimientos, iniciación de pagos y diseño de notificaciones
de acreditaciones. Es una prueba técnica ejecutable con simuladores; no constituye
una integración productiva con el Core bancario.

## 2. Tecnologías
- Java 21
- Spring Boot (versión definida en `pom.xml`)
- Maven
- Spring Web, Spring Data JPA, Spring Security y OAuth2 Resource Server
- H2 para ejecución local, si se conserva la configuración en memoria
- PostgreSQL Driver disponible para una configuración futura

## 3. Estructura lógica
- `controllers`: controladores REST y DTO.
- `services`: coordinación de casos de uso.
- `domain`: modelo y estados de pago.
- `integration/core`: adaptador simulador del Core SOAP.
- `integration/events`: punto de entrada de eventos de acreditación.
- `integration/notifications`: adaptador de notificaciones a aliados.
- `persistence/repositories`: repositorios del arquetipo.
- `config`: configuración y manejo global de errores.

## 4. Requisitos previos
- JDK 21.
- IntelliJ IDEA u otro IDE compatible.
- Maven o Maven Wrapper, si está incluido.
- Puerto 8080 disponible.

## 5. Configuración y ejecución
1. Abrir el proyecto como proyecto Maven.
2. Configurar Java 21 como JDK del proyecto.
3. Revisar `src/main/resources/application.properties`.
4. Ejecutar `Plataformab2bApplication`.
5. Verificar el inicio en `http://localhost:8080`.

Si H2 está configurada en memoria, los datos se pierden al detener o reiniciar
la aplicación. Utilizar exclusivamente datos ficticios.

## 6. Endpoints del arquetipo

| Método | Ruta | Uso |
|---|---|---|
| GET | `/salud` | Verificar disponibilidad |
| GET | `/v1/cuentas/{numeroCuenta}/saldo` | Consultar saldo simulado |
| GET | `/v1/cuentas/{numeroCuenta}/movimientos` | Consultar movimientos simulados |
| POST | `/v1/pagos` | Crear solicitud de pago |
| POST | `/v1/pagos/{pagoId}/aprobacion` | Aprobar pago |
| POST | `/v1/pagos/{pagoId}/ejecucion` | Solicitar ejecución |
| GET | `/v1/pagos/{pagoId}` | Consultar estado |

Cotejar las rutas y campos con los controladores de la versión final del código.

## 7. Pruebas con Postman

Configurar `baseUrl` como `http://localhost:8080`.

### 7.1 Crear pago
`POST {{baseUrl}}/v1/pagos`

Header: `Idempotency-Key: prueba-001`

```json
{
  "identificadorSolicitud": "sol-001",
  "cuentaOrigen": "001-123",
  "cuentaDestino": "002-456",
  "importe": 125.50,
  "moneda": "USD",
  "concepto": "Pago de prueba",
  "creadoPor": "usuario1"
}
```

Guardar `identificadorPago` de la respuesta.

### 7.2 Aprobar pago
`POST {{baseUrl}}/v1/pagos/{pagoId}/aprobacion`

```json
{
  "aprobadoPor": "usuario2"
}
```

### 7.3 Ejecutar y consultar
- `POST {{baseUrl}}/v1/pagos/{pagoId}/ejecucion`
- `GET {{baseUrl}}/v1/pagos/{pagoId}`

### 7.4 Idempotencia
- Misma clave y mismo body: recupera el pago existente.
- Misma clave y body diferente: el arquetipo corregido devuelve HTTP 409.
- Clave nueva: registra otra solicitud.

La idempotencia actual reside en memoria. No sobrevive a reinicios ni equivale
a una solución durable y distribuida.

### 7.5 Timeout ambiguo
En `integration/core/AdaptadorCoreSoap.java`, seleccionar `TIMEOUT_AMBIGUO`
para simular una respuesta no concluyente. El pago pasa a `DESCONOCIDO` y una
nueva solicitud de ejecución se rechaza con HTTP 409.

La simulación no realiza una transferencia real ni demuestra que el Core haya
debitado fondos. La conciliación real con `WS_ConsultaTransferencia` no está
implementada.

## 8. Contratos
- `openapi.yaml`: contrato REST propuesto para consultas y pagos.
- `asyncapi.yaml`: contrato propuesto para eventos de acreditación.

Los esquemas de saldo, movimientos y evento son de referencia: cotejarlos con
los DTO reales y acordarlos con los propietarios de Core y mensajería.

## 9. Limitaciones conocidas
- Consultas de saldo y movimientos simuladas; no invocan SOAP real.
- Adaptador del Core simulado; no hay conexión real a `WS_Transferencia`.
- No se implementa conciliación real con `WS_ConsultaTransferencia`.
- Pagos e idempotencia en memoria; los datos se pierden al reiniciar.
- La idempotencia no sustituye restricciones únicas y transacciones de base
  de datos para escenarios concurrentes o múltiples instancias.
- OAuth 2.0/OIDC, consentimiento, autorización por cuenta y revocación requieren
  integración y validación institucional.
- Consumidor de eventos y webhooks son puntos de extensión, no conexiones
  productivas a la cola ni a los ERPs.
- La política completa de doble aprobación para pagos superiores a USD 10.000
  requiere validación e implementación conforme a las reglas del banco.
- No se han realizado pruebas de carga contra infraestructura real.

## 10. Seguridad
Usar datos ficticios. No registrar tokens, credenciales, números de cuenta reales
ni información personal de terceros. Antes de uso productivo se requiere revisión
de Seguridad, Cumplimiento, Operaciones y propietarios del Core.

## 11. Colección Postman
Importar la colección Postman entregada junto con el proyecto y verificar que
sus variables y rutas correspondan a esta versión del arquetipo.

## 12. Estado
Prototipo académico de arquitectura. Demuestra separación de responsabilidades,
contratos, flujos y tratamiento inicial de idempotencia y timeout ambiguo;
no está listo para producción.
