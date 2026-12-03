package parqueadero.impresion;

import parqueadero.modelo.Registro;

public class ConsolaTicketPrinter implements TicketPrinter {

    @Override
    public void imprimirEntrada(Registro registro) {
        System.out.println("==============================");
        System.out.println("     PARQUEADERO EL PARQUE");
        System.out.println("      TIQUETE DE ENTRADA");
        System.out.println("==============================");
        System.out.println("Vehiculo: " + registro.tipo + " " + registro.identificador);
        System.out.println("Cliente:  " + registro.cliente.getNombre());
        System.out.println("Entrada:  " + registro.horaEntrada.toLocalTime());
        System.out.println("==============================");
        System.out.println();
    }

    @Override
    public void imprimirSalida(Registro registro, long horas, String valorTexto) {
        System.out.println("==============================");
        System.out.println("     PARQUEADERO EL PARQUE");
        System.out.println("      TIQUETE DE SALIDA");
        System.out.println("==============================");
        System.out.println("Vehiculo: " + registro.tipo + " " + registro.identificador);
        System.out.println("Cliente:  " + registro.cliente.getNombre());
        System.out.println("Entrada:  " + registro.horaEntrada.toLocalTime());
        System.out.println("Salida:   " + registro.horaSalida.toLocalTime());
        System.out.println("Tiempo:   " + horas + " h");
        System.out.println("Valor:    " + valorTexto);
        System.out.println("Pago:     " + registro.medioPago);
        if (registro.referencia != null && !registro.referencia.equals("")) {
            System.out.println("Ref.:     " + registro.referencia);
        }
        System.out.println("==============================");
    }
}
