package parqueadero.servicio;

import parqueadero.modelo.Cliente;
import parqueadero.modelo.Registro;

public interface PresentadorTickets {
    void entrada(String tipo, String id, Cliente cliente, String hora);
    void salida(Registro registro, String hora, long horas, boolean mensualidad, String referencia);
}
