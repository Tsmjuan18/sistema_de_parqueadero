package parqueadero.app;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import parqueadero.caja.CierreCaja;
import parqueadero.impresion.ConsolaTicketPrinter;
import parqueadero.modelo.Bicicleta;
import parqueadero.modelo.Camioneta;
import parqueadero.modelo.Carro;
import parqueadero.modelo.Cliente;
import parqueadero.modelo.ClienteMensualidad;
import parqueadero.modelo.Moto;
import parqueadero.notificacion.NotificadorCorreo;
import parqueadero.pago.Daviplata;
import parqueadero.pago.Efectivo;
import parqueadero.pago.MedioPago;
import parqueadero.pago.Nequi;
import parqueadero.pago.Tarjeta;
import parqueadero.reporte.ReporteMensual;
import parqueadero.reporte.TipoVehiculo;
import parqueadero.repositorio.RepositorioMemoria;
import parqueadero.roles.Administrador;
import parqueadero.roles.Taquillero;
import parqueadero.servicio.ParqueaderoService;

public class Main {

    public static void main(String[] args) {
        RepositorioMemoria repositorio = new RepositorioMemoria();
        NotificadorCorreo notificador = new NotificadorCorreo();

        List<MedioPago> medios = new ArrayList<>();
        medios.add(new Efectivo());
        medios.add(new Tarjeta());
        medios.add(new Nequi());
        medios.add(new Daviplata());

        List<TipoVehiculo> tipos = new ArrayList<>();
        tipos.add(new TipoVehiculo("CARRO", "Carros"));
        tipos.add(new TipoVehiculo("MOTO", "Motos"));
        tipos.add(new TipoVehiculo("BICICLETA", "Bicicletas"));
        tipos.add(new TipoVehiculo("CAMIONETA", "Camionetas"));

        CierreCaja cierreCaja = new CierreCaja(medios);
        ReporteMensual reporteMensual = new ReporteMensual(repositorio, tipos);
        ParqueaderoService servicio = new ParqueaderoService(repositorio, notificador, new ConsolaTicketPrinter(),
                medios, cierreCaja, reporteMensual);
        Taquillero taquillero = new Taquillero("Pedro", servicio);
        Administrador administrador = new Administrador("Laura", servicio);

        Cliente ana = new Cliente("Ana Gomez", "ana@correo.com", false);
        Cliente luis = new Cliente("Luis Rios", null, true);
        Cliente marta = new ClienteMensualidad("Marta Lopez", "marta@correo.com");
        Cliente jorge = new Cliente("Jorge Perez", null, false);

        taquillero.registrarEntrada(new Carro("ABC123"), ana, LocalDateTime.of(2026, 11, 27, 8, 0));
        taquillero.registrarEntrada(new Moto("XYZ98F"), luis, LocalDateTime.of(2026, 11, 27, 8, 15));
        taquillero.registrarEntrada(new Bicicleta("B-07"), luis, LocalDateTime.of(2026, 11, 27, 8, 30));
        taquillero.registrarEntrada(new Carro("DEF456"), marta, LocalDateTime.of(2026, 11, 27, 9, 0));
        taquillero.registrarEntrada(new Carro("GHI789"), jorge, LocalDateTime.of(2026, 11, 27, 9, 10));

        taquillero.registrarSalida("ABC123", LocalDateTime.of(2026, 11, 27, 10, 20), "EFECTIVO");
        taquillero.registrarSalida("XYZ98F", LocalDateTime.of(2026, 11, 27, 9, 0), "NEQUI");
        taquillero.registrarSalida("B-07", LocalDateTime.of(2026, 11, 27, 12, 0), "TARJETA");
        taquillero.registrarSalida("DEF456", LocalDateTime.of(2026, 11, 27, 17, 0), "EFECTIVO");
        taquillero.registrarSalida("ZZZ000", LocalDateTime.of(2026, 11, 27, 17, 5), "EFECTIVO");

        taquillero.registrarEntrada(new Camioneta("JKL321"), jorge, LocalDateTime.of(2026, 11, 27, 13, 0));
        taquillero.registrarSalida("JKL321", LocalDateTime.of(2026, 11, 27, 15, 30), "DAVIPLATA");

        administrador.cerrarCaja();
        administrador.generarReporteMensual();
        administrador.enviarCorreoPromocional("Este fin de semana la primera hora es gratis.");
    }
}
