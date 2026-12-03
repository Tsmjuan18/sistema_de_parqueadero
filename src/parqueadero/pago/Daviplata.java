package parqueadero.pago;

public class Daviplata implements MedioPago {

    private double total = 0;
    private int consecutivo = 2000;

    @Override
    public String getClave() {
        return "DAVIPLATA";
    }

    @Override
    public String getEtiqueta() {
        return "Daviplata";
    }

    @Override
    public ResultadoPago procesar(double valor) {
        consecutivo++;
        total = total + valor;
        return new ResultadoPago(valor, "DAVIPLATA-" + consecutivo);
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
