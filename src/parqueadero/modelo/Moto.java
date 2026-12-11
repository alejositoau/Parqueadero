package parqueadero.modelo;

public class Moto extends Vehiculo {

    public Moto(String placa) {
        super(placa, "MOTO");
    }

    @Override
    public String getIdentificador() { return getPlaca(); }
}
