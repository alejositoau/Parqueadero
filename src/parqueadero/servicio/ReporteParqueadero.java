package parqueadero.servicio;

import java.util.List;
import parqueadero.modelo.Registro;

/** Construye el resumen de actividad a partir de los registros. */
public class ReporteParqueadero implements GeneradorReporte {
    public void generar(List<Registro> registros) {
        int carros = 0, motos = 0, bicicletas = 0;
        double ingresos = 0;
        for (Registro r : registros) {
            if (r.tipo.equals("CARRO")) carros++;
            else if (r.tipo.equals("MOTO")) motos++;
            else if (r.tipo.equals("BICICLETA")) bicicletas++;
            if (!r.activo) ingresos += r.valor;
        }
        System.out.println("====== REPORTE MENSUAL =======");
        System.out.println("Carros:     " + carros);
        System.out.println("Motos:      " + motos);
        System.out.println("Bicicletas: " + bicicletas);
        System.out.println("Ingresos:   " + CajaParqueadero.dinero(ingresos));
        System.out.println("==============================\n");
    }
}
