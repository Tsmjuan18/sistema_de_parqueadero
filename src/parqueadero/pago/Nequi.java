package parqueadero.pago;

public class Nequi implements MedioPago {

    private double total = 0;
    private int consecutivo = 1000;

    @Override
    public String getClave() {
        return "NEQUI";
    }

    @Override
    public String getEtiqueta() {
        return "Nequi";
    }

    @Override
    public ResultadoPago procesar(double valor) {
        consecutivo++;
        total = total + valor;
        return new ResultadoPago(valor, "NEQUI-" + consecutivo);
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
