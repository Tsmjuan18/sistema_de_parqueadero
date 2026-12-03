# Sistema de Parqueadero "El Parque"

Trabajo final de refactorizacion aplicando los principios SOLID sobre un sistema
de parqueadero en Java 17+ (sin Maven, Gradle ni librerias externas).

## Parte 1. Analisis SOLID del codigo base

| Principio | Clase y metodo | Problema identificado | Cambio futuro que se vuelve dificil |
|---|---|---|---|
| **SRP** | `ParqueaderoService` (`registrarEntrada`, `registrarSalida`, `cerrarCaja`, `generarReporteMensual`, `enviarCorreoPromocional`) | Una sola clase concentra registro, control de cupos, calculo de tarifa y descuentos, cobro, impresion de tiquetes, notificacion, cierre de caja y reportes. | Cambiar el formato del tiquete, agregar un reporte o una notificacion obliga a editar la misma clase que orquesta todo el negocio. |
| **OCP** | `ParqueaderoService.registrarEntrada` (`switch` por tipo para cupos) y `registrarSalida` (`if/else` por tipo para tarifa y `switch` por medio de pago) | Cada vehiculo o medio de pago nuevo exige modificar condicionales ya existentes y probados. | Camioneta y Daviplata obligan a tocar `registrarEntrada`/`registrarSalida`, arriesgando la logica que ya funcionaba. |
| **LSP** | `Bicicleta.getPlaca` | Sobrescribe el contrato de `Vehiculo` lanzando `UnsupportedOperationException`; por eso el servicio necesita `instanceof Bicicleta`. | Cualquier uso generico de `Vehiculo` (reportes, impresion, busquedas) se rompe con bicicletas. |
| **LSP** | `ClienteMensualidad.pagar` | El padre `Cliente` promete `pagar(...)`, pero el subtipo lo prohibe con excepcion; obliga a `instanceof ClienteMensualidad` en tres lugares. | Tratar a todos los clientes de forma uniforme (promociones, facturacion, reportes) revienta con mensualidades. |
| **ISP** | `OperacionesParqueadero` (implementada por `Taquillero` y `Administrador`) | Interfaz "gorda": obliga a `Taquillero` a implementar `cerrarCaja` (lanza excepcion) y reportes/promos vacios, y a `Administrador` a implementar `registrarEntrada`/`registrarSalida` (lanzan excepcion). | Agregar un nuevo rol u operacion fuerza a todos los roles a implementar metodos que no usan, multiplicando excepciones y cuerpos vacios. |
| **DIP** | `ParqueaderoService` campos `new RepositorioMemoria()` y `new NotificadorCorreo()` | La politica de alto nivel depende de implementaciones concretas de bajo nivel creadas internamente. | Cambiar persistencia (BD/archivo) o notificacion (SMS/WhatsApp) exige modificar el servicio. |

## Parte 2 y Parte 3. Cambios realizados

Esta seccion se completa a medida que avanza la refactorizacion y la extension.
