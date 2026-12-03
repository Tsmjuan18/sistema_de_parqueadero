package parqueadero.pago;

public class Efectivo implements MedioPago {

    private double total = 0;

    @Override
    public String getClave() {
        return "EFECTIVO";
    }

    @Override
    public String getEtiqueta() {
        return "Efectivo";
    }

    @Override
    public ResultadoPago procesar(double valor) {
        total = total + valor;
        return new ResultadoPago(valor, null);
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
