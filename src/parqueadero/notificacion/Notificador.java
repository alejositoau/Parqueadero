package parqueadero.notificacion;

public interface Notificador {
    void enviar(String destino, String asunto, String mensaje);
}
