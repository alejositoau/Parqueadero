package parqueadero.servicio;

import parqueadero.modelo.Cliente;

public class TarifaBicicleta implements TarifaVehiculo {
    public String tipo() { return "BICICLETA"; }
    public int cupos() { return 5; }
    public double calcular(long horas, Cliente cliente) { return TarifaCarro.descontar(horas * 500, cliente); }
}
