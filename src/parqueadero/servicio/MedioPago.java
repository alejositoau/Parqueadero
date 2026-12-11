package parqueadero.servicio;

public interface MedioPago {
    String nombre();
    ResultadoPago procesar(double valor, GestionCaja caja);
}
