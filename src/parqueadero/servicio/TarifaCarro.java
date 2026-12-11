package parqueadero.servicio;

import parqueadero.modelo.Cliente;

public class TarifaCarro implements TarifaVehiculo {
    public String tipo() { return "CARRO"; }
    public int cupos() { return 2; }
    public double calcular(long horas, Cliente cliente) { return descontar(horas * 4000, cliente); }
    static double descontar(double valor, Cliente cliente) {
        return cliente.isEstudiante() ? valor * 0.90 : valor;
    }
}
