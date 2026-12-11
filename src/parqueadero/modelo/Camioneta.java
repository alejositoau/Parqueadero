package parqueadero.modelo;

public class Camioneta extends Vehiculo {

    public Camioneta(String placa) {
        super(placa, "CAMIONETA");
    }

    @Override
    public String getIdentificador() { return getPlaca(); }
}
