# Parqueadero El Parque

Ejemplo de consola en Java que registra entradas y salidas, calcula tarifas, acepta pagos, cierra caja, genera un reporte y envía notificaciones simuladas.

## Requisitos y ejecución

Se requiere Java 17 o posterior. Desde la raíz del proyecto:

```sh
mkdir -p out
javac --release 17 -d out $(find src -name '*.java')
java -cp out parqueadero.app.Main
```

La ejecución de `parqueadero.app.Main` reproduce el flujo de demostración. Su salida esperada está en [salida-esperada.txt](salida-esperada.txt).

## Parte 1. Análisis del código base

Violaciones identificadas en el código base (commit `28c08d3`), antes de refactorizar:

| Principio | Clase y método | Problema identificado | Cambio futuro que se vuelve difícil |
|---|---|---|---|
| **SRP** | `ParqueaderoService` (todos sus métodos) | Una sola clase registra entradas y salidas, calcula tarifas, cobra, lleva los acumulados de caja, imprime tiquetes, arma el reporte y envía correos. | Cambiar el formato del tiquete o del cierre de caja obliga a editar la clase que también calcula tarifas y cobra, con riesgo de dañar lo que ya funcionaba. |
| **OCP** | `ParqueaderoService.registrarEntrada` y `registrarSalida` | Los cupos y las tarifas se deciden con `switch` e `if/else` sobre el tipo de vehículo, y el cobro con un `switch` sobre el medio de pago. | Recibir camionetas o aceptar Daviplata obliga a modificar métodos que ya funcionaban. |
| **LSP** | `Bicicleta.getPlaca` y `ClienteMensualidad.pagar` | Ambos lanzan `UnsupportedOperationException`, así que no cumplen el contrato de `Vehiculo` y `Cliente`. Por eso el servicio recurre a `instanceof Bicicleta` e `instanceof ClienteMensualidad`. | Cualquier tipo nuevo de vehículo o de cliente con comportamiento distinto obliga a agregar más `instanceof`, y el código que usa la clase base puede fallar en ejecución. |
| **ISP** | `OperacionesParqueadero` y `Taquillero.cerrarCaja`, `generarReporteMensual`, `enviarCorreoPromocional` | La interfaz agrupa operaciones de dos roles. `Taquillero` debe implementar métodos que no le corresponden: uno lanza excepción y dos quedan vacíos. | Agregar una operación solo de administrador obliga a modificar la interfaz y a tocar `Taquillero`, que no la usa. |
| **DIP** | `ParqueaderoService` (atributos `repositorio` y `notificador`) | El servicio crea con `new` las clases concretas `RepositorioMemoria` y `NotificadorCorreo`, y depende de ellas. | Cambiar a una base de datos o a un correo real, o probar el servicio con dobles, obliga a editar el servicio. |

## Evolución SOLID

Cada etapa está registrada en un commit independiente; los commits siguientes contienen las anteriores:

1. **SRP — `0c8ef9a`**: se extrajeron la gestión de caja, los reportes y la presentación de tiquetes a clases con responsabilidades específicas.
2. **OCP — `21c7b42`**: las tarifas y los medios de pago se implementaron como estrategias que se pueden extender.
3. **LSP — `58b70da`**: los vehículos exponen un identificador válido según su tipo y los clientes con mensualidad respetan el contrato de `Cliente`.
4. **ISP — `8b41980`**: los roles reciben interfaces pequeñas según sus operaciones; ya no implementan métodos vacíos o que deban rechazar.
5. **DIP — etapa final**: `ParqueaderoService` depende de abstracciones para repositorio, notificaciones, caja, reportes y tiquetes. `Main` configura las implementaciones concretas y las estrategias.

## Reglas de la demostración

- Capacidad: 2 carros, 3 motos y 5 bicicletas.
- Tarifa por hora iniciada: carro $4.000, moto $2.000, bicicleta $500.
- Los estudiantes reciben 10% de descuento y a clientes con mensualidad no se les cobra por evento.
- Tarjeta aplica un recargo de 3%; Nequi genera una referencia consecutiva.
- El cierre de caja presenta los acumulados y los reinicia. El reporte cuenta los registros finalizados e informa sus ingresos.

Las salidas, reglas y canales de notificación están simulados en memoria y por consola; no hay persistencia ni envío real de correo.
