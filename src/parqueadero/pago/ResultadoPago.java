package parqueadero.pago;

public class ResultadoPago {

    private final double monto;
    private final String referencia;

    public ResultadoPago(double monto, String referencia) {
        this.monto = monto;
        this.referencia = referencia;
    }

    public double getMonto() {
        return monto;
    }

    public String getReferencia() {
        return referencia;
    }
}
