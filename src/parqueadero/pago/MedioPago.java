package parqueadero.pago;

public interface MedioPago {

    String getClave();

    String getEtiqueta();

    ResultadoPago procesar(double valor);

    double getTotal();

    void reiniciar();
}
