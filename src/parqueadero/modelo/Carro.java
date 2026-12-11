package parqueadero.modelo;

public class Carro extends Vehiculo {

    public Carro(String placa) {
        super(placa, "CARRO");
    }

    @Override
    public String getIdentificador() { return getPlaca(); }
}
