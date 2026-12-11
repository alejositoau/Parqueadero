package parqueadero.servicio;

import parqueadero.modelo.Cliente;

public class TarifaMoto implements TarifaVehiculo {
    public String tipo() { return "MOTO"; }
    public int cupos() { return 3; }
    public double calcular(long horas, Cliente cliente) { return TarifaCarro.descontar(horas * 2000, cliente); }
}
