package parqueadero.modelo;

public class Carro extends VehiculoConPlaca {

    public Carro(String placa) {
        super(placa, "CARRO");
    }

    @Override
    public int getCupos() {
        return 2;
    }

    @Override
    public double calcularValorBase(long horas) {
        return horas * 4000;
    }
}
