package parqueadero.modelo;

public class Bicicleta extends Vehiculo {

    private String codigoFicha;

    public Bicicleta(String codigoFicha) {
        super("BICICLETA");
        this.codigoFicha = codigoFicha;
    }

    @Override
    public String getIdentificador() {
        return codigoFicha;
    }

    @Override
    public int getCupos() {
        return 5;
    }

    @Override
    public double calcularValorBase(long horas) {
        return horas * 500;
    }

    public String getCodigoFicha() {
        return codigoFicha;
    }
}
