package parqueadero.repositorio;

import java.util.List;
import parqueadero.modelo.Registro;

public interface RepositorioRegistros {
    void guardar(Registro registro);
    Registro buscarActivo(String identificador);
    int contarActivosPorTipo(String tipo);
    List<Registro> listar();
}
