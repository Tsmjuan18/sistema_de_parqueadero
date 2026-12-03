package parqueadero.modelo;

public abstract class VehiculoConPlaca extends Vehiculo {

    private String placa;

    protected VehiculoConPlaca(String placa, String tipo) {
        super(tipo);
        this.placa = placa;
    }

    @Override
    public String getIdentificador() {
        return placa;
    }

    public String getPlaca() {
        return placa;
    }
}
