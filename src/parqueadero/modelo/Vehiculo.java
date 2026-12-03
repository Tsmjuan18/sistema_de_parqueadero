package parqueadero.modelo;

public abstract class Vehiculo {

    private String tipo;

    protected Vehiculo(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public abstract String getIdentificador();

    public abstract int getCupos();

    public abstract double calcularValorBase(long horas);
}
