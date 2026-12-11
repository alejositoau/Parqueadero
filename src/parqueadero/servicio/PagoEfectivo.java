package parqueadero.servicio;

public class PagoEfectivo implements MedioPago {
    public String nombre() { return "EFECTIVO"; }
    public ResultadoPago procesar(double valor, GestionCaja caja) {
        caja.registrarPago(nombre(), valor);
        return new ResultadoPago(valor, "");
    }
}
