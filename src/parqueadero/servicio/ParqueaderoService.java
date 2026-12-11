package parqueadero.servicio;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import parqueadero.modelo.Bicicleta;
import parqueadero.modelo.Cliente;
import parqueadero.modelo.ClienteMensualidad;
import parqueadero.modelo.Registro;
import parqueadero.modelo.Vehiculo;
import parqueadero.notificacion.NotificadorCorreo;
import parqueadero.repositorio.RepositorioMemoria;

public class ParqueaderoService {

    private RepositorioMemoria repositorio = new RepositorioMemoria();
    private NotificadorCorreo notificador = new NotificadorCorreo();

    private CajaParqueadero caja = new CajaParqueadero();
    private ReporteParqueadero reporte = new ReporteParqueadero();
    private ImpresoraTickets impresora = new ImpresoraTickets();
    private final Map<String, TarifaVehiculo> tarifas = new HashMap<>();
    private final Map<String, MedioPago> mediosPago = new HashMap<>();

    public ParqueaderoService() {
        for (TarifaVehiculo tarifa : Arrays.asList(new TarifaCarro(), new TarifaMoto(), new TarifaBicicleta()))
            tarifas.put(tarifa.tipo(), tarifa);
        for (MedioPago medio : Arrays.asList(new PagoEfectivo(), new PagoTarjeta(), new PagoNequi()))
            mediosPago.put(medio.nombre(), medio);
    }

    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {
        String identificador;
        if (vehiculo instanceof Bicicleta) {
            identificador = ((Bicicleta) vehiculo).getCodigoFicha();
        } else {
            identificador = vehiculo.getPlaca();
        }

        TarifaVehiculo tarifa = tarifas.get(vehiculo.getTipo());
        if (tarifa == null) {
            System.out.println("Tipo de vehiculo no soportado: " + vehiculo.getTipo());
            return;
        }

        if (repositorio.contarActivosPorTipo(vehiculo.getTipo()) >= tarifa.cupos()) {
            System.out.println("No hay cupo para " + vehiculo.getTipo() + " (" + identificador + ")");
            System.out.println();
            return;
        }

        Registro registro = new Registro();
        registro.identificador = identificador;
        registro.tipo = vehiculo.getTipo();
        registro.cliente = cliente;
        registro.horaEntrada = hora;
        registro.activo = true;
        repositorio.guardar(registro);

        impresora.entrada(vehiculo.getTipo(), identificador, cliente, hora.toLocalTime().toString());
    }

    public void registrarSalida(String identificador, LocalDateTime hora, String medioPago) {
        Registro registro = repositorio.buscarActivo(identificador);
        if (registro == null) {
            System.out.println("No se encontro el vehiculo " + identificador);
            System.out.println();
            return;
        }

        long minutos = Duration.between(registro.horaEntrada, hora).toMinutes();
        long horas = minutos / 60;
        if (minutos % 60 != 0) {
            horas = horas + 1;
        }

        TarifaVehiculo tarifa = tarifas.get(registro.tipo);
        double valor = tarifa.calcular(horas, registro.cliente);

        if (registro.cliente instanceof ClienteMensualidad) {
            valor = 0;
        }

        MedioPago estrategiaPago = mediosPago.get(medioPago);
        if (estrategiaPago == null) {
            System.out.println("Medio de pago no valido: " + medioPago);
            System.out.println();
            return;
        }
        ResultadoPago pago = estrategiaPago.procesar(valor, caja);
        valor = pago.valor;
        String referencia = pago.referencia;

        if (!(registro.cliente instanceof ClienteMensualidad)) {
            registro.cliente.pagar(valor);
        }

        registro.horaSalida = hora;
        registro.valor = valor;
        registro.medioPago = medioPago;
        registro.activo = false;

        impresora.salida(registro, hora.toLocalTime().toString(), horas,
                registro.cliente instanceof ClienteMensualidad, referencia);

        if (registro.cliente.getCorreo() != null) {
            notificador.enviar(registro.cliente.getCorreo(), "Salida registrada",
                    "Su vehiculo " + registro.identificador + " salio a las " + hora.toLocalTime() + ".");
        }
        System.out.println();
    }

    public void cerrarCaja() {
        caja.cerrar();
    }

    public void generarReporteMensual() {
        reporte.generar(repositorio.listar());
    }

    public void enviarCorreoPromocional(String mensaje) {
        for (Registro r : repositorio.listar()) {
            if (r.cliente.getCorreo() != null) {
                notificador.enviar(r.cliente.getCorreo(), "Promocion", mensaje);
            }
        }
        System.out.println();
    }
}
