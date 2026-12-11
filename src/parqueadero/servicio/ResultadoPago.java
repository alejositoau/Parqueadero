package parqueadero.servicio;

public class ResultadoPago {
    public final double valor;
    public final String referencia;
    public ResultadoPago(double valor, String referencia) {
        this.valor = valor;
        this.referencia = referencia;
    }
}
