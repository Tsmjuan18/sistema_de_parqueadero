package parqueadero.servicio;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import parqueadero.caja.CierreCaja;
import parqueadero.impresion.TicketPrinter;
import parqueadero.modelo.Cliente;
import parqueadero.modelo.Cobro;
import parqueadero.modelo.Registro;
import parqueadero.modelo.Vehiculo;
import parqueadero.notificacion.Notificador;
import parqueadero.pago.MedioPago;
import parqueadero.pago.ResultadoPago;
import parqueadero.reporte.ReporteMensual;
import parqueadero.repositorio.RepositorioRegistros;
import parqueadero.util.FormatoMoneda;

public class ParqueaderoService {

    private RepositorioRegistros repositorio;
    private Notificador notificador;
    private TicketPrinter ticketPrinter;
    private Map<String, MedioPago> medios;
    private CierreCaja cierreCaja;
    private ReporteMensual reporteMensual;

    public ParqueaderoService(RepositorioRegistros repositorio, Notificador notificador, TicketPrinter ticketPrinter,
            List<MedioPago> medios, CierreCaja cierreCaja, ReporteMensual reporteMensual) {
        this.repositorio = repositorio;
        this.notificador = notificador;
        this.ticketPrinter = ticketPrinter;
        this.medios = new HashMap<>();
        for (MedioPago medio : medios) {
            this.medios.put(medio.getClave(), medio);
        }
        this.cierreCaja = cierreCaja;
        this.reporteMensual = reporteMensual;
    }

    public void registrarEntrada(Vehiculo vehiculo, Cliente cliente, LocalDateTime hora) {
        String identificador = vehiculo.getIdentificador();

        if (repositorio.contarActivosPorTipo(vehiculo.getTipo()) >= vehiculo.getCupos()) {
            System.out.println("No hay cupo para " + vehiculo.getTipo() + " (" + identificador + ")");
            System.out.println();
            return;
        }

        Registro registro = new Registro();
        registro.identificador = identificador;
        registro.tipo = vehiculo.getTipo();
        registro.vehiculo = vehiculo;
        registro.cliente = cliente;
        registro.horaEntrada = hora;
        registro.activo = true;
        repositorio.guardar(registro);

        ticketPrinter.imprimirEntrada(registro);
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

        double valorBase = registro.vehiculo.calcularValorBase(horas);
        Cobro cobro = registro.cliente.calcularCobro(valorBase);
        double valor = cobro.getMonto();

        MedioPago medio = medios.get(medioPago);
        if (medio == null) {
            System.out.println("Medio de pago no valido: " + medioPago);
            System.out.println();
            return;
        }
        ResultadoPago resultado = medio.procesar(valor);
        valor = resultado.getMonto();
        String referencia = resultado.getReferencia();

        registro.cliente.registrarPago(valor);

        registro.horaSalida = hora;
        registro.valor = valor;
        registro.medioPago = medioPago;
        registro.referencia = referencia;
        registro.activo = false;

        String valorTexto;
        if (cobro.getDescripcion() != null) {
            valorTexto = cobro.getDescripcion();
        } else {
            valorTexto = FormatoMoneda.formatear(valor);
        }
        ticketPrinter.imprimirSalida(registro, horas, valorTexto);

        if (registro.cliente.getCorreo() != null) {
            notificador.enviar(registro.cliente.getCorreo(), "Salida registrada",
                    "Su vehiculo " + registro.identificador + " salio a las " + hora.toLocalTime() + ".");
        }
        System.out.println();
    }

    public void cerrarCaja() {
        cierreCaja.imprimir();
    }

    public void generarReporteMensual() {
        reporteMensual.imprimir();
    }

    public void enviarCorreoPromocional(String mensaje) {
        for (Registro registro : repositorio.listar()) {
            if (registro.cliente.getCorreo() != null) {
                notificador.enviar(registro.cliente.getCorreo(), "Promocion", mensaje);
            }
        }
        System.out.println();
    }
}
