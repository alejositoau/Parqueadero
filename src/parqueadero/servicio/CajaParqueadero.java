package parqueadero.servicio;

import java.util.Locale;

/** Administra los acumulados de caja y su cierre. */
public class CajaParqueadero implements GestionCaja {
    private double efectivo;
    private double tarjeta;
    private double nequi;

    public void registrarPago(String medio, double valor) {
        switch (medio) {
            case "EFECTIVO": efectivo += valor; break;
            case "TARJETA": tarjeta += valor; break;
            case "NEQUI": nequi += valor; break;
            default: throw new IllegalArgumentException("Medio de pago no valido: " + medio);
        }
    }

    public void cerrar() {
        double total = efectivo + tarjeta + nequi;
        System.out.println("======= CIERRE DE CAJA =======");
        System.out.println("Efectivo: " + dinero(efectivo));
        System.out.println("Tarjeta:  " + dinero(tarjeta));
        System.out.println("Nequi:    " + dinero(nequi));
        System.out.println("Total:    " + dinero(total));
        System.out.println("==============================\n");
        efectivo = tarjeta = nequi = 0;
    }

    static String dinero(double valor) {
        return String.format(Locale.ROOT, "$%,.0f", valor).replace(',', '.');
    }
}
