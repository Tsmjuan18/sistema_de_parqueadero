package parqueadero.impresion;

import parqueadero.modelo.Registro;

public interface TicketPrinter {

    void imprimirEntrada(Registro registro);

    void imprimirSalida(Registro registro, long horas, String valorTexto);
}
