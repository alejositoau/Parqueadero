package parqueadero.servicio;

public interface GestionCaja {
    void registrarPago(String medio, double valor);
    void cerrar();
}
