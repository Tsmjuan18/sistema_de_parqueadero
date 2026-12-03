package parqueadero.modelo;

public class Cliente {

    protected String nombre;
    protected String correo;
    protected boolean estudiante;
    protected double totalPagado;

    public Cliente(String nombre, String correo, boolean estudiante) {
        this.nombre = nombre;
        this.correo = correo;
        this.estudiante = estudiante;
    }

    public Cobro calcularCobro(double valorBase) {
        double valor = valorBase;
        if (estudiante) {
            valor = valor - (valor * 0.10);
        }
        return new Cobro(valor, null);
    }

    public void registrarPago(double valor) {
        totalPagado = totalPagado + valor;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public boolean isEstudiante() {
        return estudiante;
    }

    public double getTotalPagado() {
        return totalPagado;
    }
}
