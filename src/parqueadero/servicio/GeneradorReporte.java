package parqueadero.servicio;

import java.util.List;
import parqueadero.modelo.Registro;

public interface GeneradorReporte {
    void generar(List<Registro> registros);
}
