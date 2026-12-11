package parqueadero.servicio;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import parqueadero.modelo.Cliente;
import parqueadero.modelo.Registro;
import parqueadero.modelo.Vehiculo;
import parqueadero.notificacion.Notificador;
import parqueadero.repositorio.RepositorioRegistros;

public class ParqueaderoService {

    private final RepositorioRegistros repositorio;
    private final Notificador notificador;

    private final GestionCaja caja;
    private final GeneradorReporte reporte;
    private final PresentadorTickets impresora;
    private final Map<String, TarifaVehiculo> tarifas = new HashMap<>();
    private final Map<String, MedioPago> mediosPago = new HashMap<>();

    public ParqueaderoService(RepositorioRegistros repositorio, Notificador notificador,
            GestionCaja caja, GeneradorReporte reporte, PresentadorTickets impresora,
            Collection<TarifaVehiculo> tarifasConfiguradas, Collection<MedioPago> mediosConfigurados) {
        this.repositorio = repositorio;
        this.notificador = notificador;
        this.caja = caja;
        this.reporte = reporte;
        this.impresora = impresora;
        for (TarifaVehiculo tarifa : tarifasConfiguradas)
            tarifas.put(tarifa.tipo(), tarifa);
        for (MedioPago medio : mediosConfigurados)
            mediosPago.put(medio.nombre(), medio);
    }

    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {
        String identificador = vehiculo.getIdentificador();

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
        double valor = registro.cliente.isMensualidad() ? 0 : tarifa.calcular(horas, registro.cliente);


        MedioPago estrategiaPago = mediosPago.get(medioPago);
        if (estrategiaPago == null) {
            System.out.println("Medio de pago no valido: " + medioPago);
            System.out.println();
            return;
        }
        ResultadoPago pago = estrategiaPago.procesar(valor, caja);
        valor = pago.valor;
        String referencia = pago.referencia;

        registro.cliente.pagar(valor);

        registro.horaSalida = hora;
        registro.valor = valor;
        registro.medioPago = medioPago;
        registro.activo = false;

        impresora.salida(registro, hora.toLocalTime().toString(), horas,
                registro.cliente.isMensualidad(), referencia);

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
