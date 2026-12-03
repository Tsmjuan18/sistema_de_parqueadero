package parqueadero.pago;

public class Tarjeta implements MedioPago {

    private double total = 0;

    @Override
    public String getClave() {
        return "TARJETA";
    }

    @Override
    public String getEtiqueta() {
        return "Tarjeta";
    }

    @Override
    public ResultadoPago procesar(double valor) {
        double monto = valor + (valor * 0.03);
        total = total + monto;
        return new ResultadoPago(monto, null);
    }

    @Override
    public double getTotal() {
        return total;
    }

    @Override
    public void reiniciar() {
        total = 0;
    }
}
