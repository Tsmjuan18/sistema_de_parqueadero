package parqueadero.modelo;

public class Cobro {

    private final double monto;
    private final String descripcion;

    public Cobro(double monto, String descripcion) {
        this.monto = monto;
        this.descripcion = descripcion;
    }

    public double getMonto() {
        return monto;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
