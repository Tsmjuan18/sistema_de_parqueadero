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

### SRP - Impresion de tiquetes
Se extrajo la impresion a la interfaz `TicketPrinter` y su implementacion
`ConsolaTicketPrinter`. `ParqueaderoService` ya no conoce el formato de los
tiquetes; solo delega en el colaborador inyectado.

### DIP - Repositorio y notificacion
Se crearon las abstracciones `RepositorioRegistros` y `Notificador`.
`RepositorioMemoria` y `NotificadorCorreo` las implementan, y
`ParqueaderoService` recibe las dependencias por constructor. Solo `Main`
conoce las implementaciones concretas.

### LSP - Vehiculos
`Vehiculo` es abstracto y define `getIdentificador()`, `getCupos()` y
`calcularValorBase(horas)`. Se agrego `VehiculoConPlaca` para carros, motos y
camionetas. `Bicicleta` ya no lanza `UnsupportedOperationException`: entrega su
codigo de ficha como identificador. Se elimino el `instanceof` de vehiculo.

### LSP - Clientes
`Cliente.calcularCobro(...)` devuelve un `Cobro` con monto y descripcion.
`ClienteMensualidad` devuelve monto 0 y la descripcion "Mensualidad", sin lanzar
excepciones; su `registrarPago` es una operacion sin efecto. Se eliminaron los
tres `instanceof` de cliente.

### OCP - Medios de pago y catalogos
Se creo la interfaz `MedioPago` con `Efectivo`, `Tarjeta` y `Nequi` (recargo y
referencia encapsulados en cada clase). `CierreCaja` recorre los medios
registrados y `ReporteMensual` recorre un catalogo de `TipoVehiculo`. Ambos se
registran en `Main`, de modo que nuevas lineas se agregan sin tocar el servicio.

### ISP - Interfaces de rol
`OperacionesParqueadero` se dividio en `OperacionesTaquilla` (entrada y salida)
y `OperacionesAdministracion` (caja, reporte y promociones). Se eliminaron todos
los `UnsupportedOperationException` y los metodos vacios de los roles.

### Parte 3 - Camioneta
Nueva clase `Camioneta` (placa, 1 cupo, $5.000 por hora o fraccion) y registro
de la categoria "Camionetas" en el catalogo de `Main`. No se modifico ningun
metodo existente.

### Parte 3 - Daviplata
Nueva clase `Daviplata` (sin recargo, referencia `DAVIPLATA-` desde 2001) y
registro en la lista de medios de `Main`. No se modifico ningun metodo existente.

### Parte 3 - Escenario
Se agrego en `Main`, despues de las salidas y antes del cierre, la entrada de
JKL321 (Jorge Perez, 13:00) y su salida a las 15:30 con Daviplata. La salida
esperada quedo en `salida-esperada-parte3.txt`; `salida-esperada.txt` permanece
intacto.

## Como compilar y ejecutar

```powershell
$out = "out"
New-Item -ItemType Directory -Force $out | Out-Null
javac -d $out (Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp $out parqueadero.app.Main
```

## Verificacion final

- La salida de la Parte 2 es identica a `salida-esperada.txt` (commit `272a722`).
- La salida final es identica a `salida-esperada-parte3.txt`.
- No quedan `instanceof` ni `UnsupportedOperationException` en `src`.
- Fuera de `Main` no se crean con `new` colaboradores inyectables; solo se
  instancian objetos de valor o colecciones internas (`Registro`, `Cobro`,
  `ResultadoPago`, `HashMap`).
