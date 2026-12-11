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
