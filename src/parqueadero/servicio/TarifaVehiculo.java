package parqueadero.servicio;

import parqueadero.modelo.Cliente;

/** Regla extensible de cálculo por categoría de vehículo. */
public interface TarifaVehiculo {
    String tipo();
    int cupos();
    double calcular(long horas, Cliente cliente);
}
