package parqueadero.servicio;

import parqueadero.modelo.Cliente;

public class TarifaCamioneta implements TarifaVehiculo {
    public String tipo() { return "CAMIONETA"; }
    public int cupos() { return 1; }
    public double calcular(long horas, Cliente cliente) { return TarifaCarro.descontar(horas * 5000, cliente); }
}
