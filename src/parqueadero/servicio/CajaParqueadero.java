package parqueadero.servicio;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** Administra los acumulados de caja por medio de pago y su cierre. */
public class CajaParqueadero implements GestionCaja {
    private final Map<String, Double> acumulados = new LinkedHashMap<>();

    public CajaParqueadero(Collection<MedioPago> medios) {
        for (MedioPago medio : medios)
            acumulados.put(medio.nombre(), 0.0);
    }

    public void registrarPago(String medio, double valor) {
        if (!acumulados.containsKey(medio))
            throw new IllegalArgumentException("Medio de pago no valido: " + medio);
        acumulados.merge(medio, valor, Double::sum);
    }

    public void cerrar() {
        double total = 0;
        System.out.println("======= CIERRE DE CAJA =======");
        for (Map.Entry<String, Double> acumulado : acumulados.entrySet()) {
            System.out.println(etiqueta(acumulado.getKey()) + dinero(acumulado.getValue()));
            total += acumulado.getValue();
            acumulado.setValue(0.0);
        }
        System.out.println(etiqueta("TOTAL") + dinero(total));
        System.out.println("==============================\n");
    }

    private static String etiqueta(String nombre) {
        String texto = nombre.charAt(0) + nombre.substring(1).toLowerCase(Locale.ROOT) + ":";
        return String.format("%-9s", texto) + " ";
    }

    static String dinero(double valor) {
        return String.format(Locale.ROOT, "$%,.0f", valor).replace(',', '.');
    }
}
