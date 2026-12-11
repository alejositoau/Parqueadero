package parqueadero.servicio;

public class PagoDaviplata implements MedioPago {
    private int consecutivo = 2000;
    public String nombre() { return "DAVIPLATA"; }
    public ResultadoPago procesar(double valor, GestionCaja caja) {
        caja.registrarPago(nombre(), valor);
        return new ResultadoPago(valor, "DAVIPLATA-" + (++consecutivo));
    }
}
