package parqueadero.modelo;

public class Camioneta extends VehiculoConPlaca {

    public Camioneta(String placa) {
        super(placa, "CAMIONETA");
    }

    @Override
    public int getCupos() {
        return 1;
    }

    @Override
    public double calcularValorBase(long horas) {
        return horas * 5000;
    }
}
