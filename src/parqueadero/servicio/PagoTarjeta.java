package parqueadero.servicio;

public class PagoTarjeta implements MedioPago {
    public String nombre() { return "TARJETA"; }
    public ResultadoPago procesar(double valor, CajaParqueadero caja) {
        double cobrado = valor * 1.03;
        caja.registrarPago(nombre(), cobrado);
        return new ResultadoPago(cobrado, "");
    }
}
