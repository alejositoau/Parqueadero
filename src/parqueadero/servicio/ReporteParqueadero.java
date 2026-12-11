package parqueadero.servicio;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import parqueadero.modelo.Registro;

/** Construye el resumen de actividad a partir de los registros. */
public class ReporteParqueadero implements GeneradorReporte {
    private final List<String> tipos = new ArrayList<>();

    public ReporteParqueadero(Collection<TarifaVehiculo> tarifas) {
        for (TarifaVehiculo tarifa : tarifas)
            tipos.add(tarifa.tipo());
    }

    public void generar(List<Registro> registros) {
        Map<String, Integer> conteo = new LinkedHashMap<>();
        for (String tipo : tipos)
            conteo.put(tipo, 0);
        double ingresos = 0;
        for (Registro r : registros) {
            conteo.computeIfPresent(r.tipo, (tipo, cantidad) -> cantidad + 1);
            if (!r.activo) ingresos += r.valor;
        }
        System.out.println("====== REPORTE MENSUAL =======");
        for (Map.Entry<String, Integer> fila : conteo.entrySet())
            System.out.println(String.format("%-12s", etiqueta(fila.getKey())) + fila.getValue());
        System.out.println("Ingresos:   " + CajaParqueadero.dinero(ingresos));
        System.out.println("==============================\n");
    }

    private static String etiqueta(String tipo) {
        return tipo.charAt(0) + tipo.substring(1).toLowerCase(Locale.ROOT) + "s:";
    }
}
