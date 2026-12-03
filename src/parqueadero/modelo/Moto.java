package parqueadero.modelo;

public class Moto extends VehiculoConPlaca {

    public Moto(String placa) {
        super(placa, "MOTO");
    }

    @Override
    public int getCupos() {
        return 3;
    }

    @Override
    public double calcularValorBase(long horas) {
        return horas * 2000;
    }
}
