package parqueadero.servicio;

import parqueadero.modelo.Cliente;
import parqueadero.modelo.Registro;

/** Presenta en consola los comprobantes de entrada y salida. */
public class ImpresoraTickets implements PresentadorTickets {
    public void entrada(String tipo, String id, Cliente cliente, String hora) {
        encabezado("ENTRADA");
        System.out.println("Vehiculo: " + tipo + " " + id);
        System.out.println("Cliente:  " + cliente.getNombre());
        System.out.println("Entrada:  " + hora);
        pie();
        System.out.println();
    }

    public void salida(Registro r, String hora, long horas, boolean mensualidad, String referencia) {
        encabezado("SALIDA");
        System.out.println("Vehiculo: " + r.tipo + " " + r.identificador);
        System.out.println("Cliente:  " + r.cliente.getNombre());
        System.out.println("Entrada:  " + r.horaEntrada.toLocalTime());
        System.out.println("Salida:   " + hora);
        System.out.println("Tiempo:   " + horas + " h");
        System.out.println("Valor:    " + (mensualidad ? "Mensualidad" : CajaParqueadero.dinero(r.valor)));
        System.out.println("Pago:     " + r.medioPago);
        if (!referencia.isEmpty()) System.out.println("Ref.:     " + referencia);
        pie();
    }

    private void encabezado(String tipo) {
        System.out.println("==============================");
        System.out.println("     PARQUEADERO EL PARQUE");
        System.out.println("      TIQUETE DE " + tipo);
        System.out.println("==============================");
    }

    private void pie() {
        System.out.println("==============================");
    }
}
