package parqueadero.roles;

import parqueadero.servicio.ParqueaderoService;

public class Administrador implements OperacionesCaja, OperacionesReportes, OperacionesPromocion {

    private ParqueaderoService servicio;

    public Administrador(ParqueaderoService servicio) {
        this.servicio = servicio;
    }

    @Override
    public void cerrarCaja() {
        servicio.cerrarCaja();
    }

    @Override
    public void generarReporteMensual() {
        servicio.generarReporteMensual();
    }

    @Override
    public void enviarCorreoPromocional(String mensaje) {
        servicio.enviarCorreoPromocional(mensaje);
    }
}
