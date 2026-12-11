package parqueadero.servicio;

public class PagoNequi implements MedioPago {
    private int consecutivo = 1000;
    public String nombre() { return "NEQUI"; }
    public ResultadoPago procesar(double valor, CajaParqueadero caja) {
        caja.registrarPago(nombre(), valor);
        return new ResultadoPago(valor, "NEQUI-" + (++consecutivo));
    }
}
