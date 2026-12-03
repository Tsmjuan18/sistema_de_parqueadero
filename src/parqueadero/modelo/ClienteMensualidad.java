package parqueadero.modelo;

public class ClienteMensualidad extends Cliente {

    public ClienteMensualidad(String nombre, String correo) {
        super(nombre, correo, false);
    }

    @Override
    public Cobro calcularCobro(double valorBase) {
        return new Cobro(0, "Mensualidad");
    }

    @Override
    public void registrarPago(double valor) {
    }
}
