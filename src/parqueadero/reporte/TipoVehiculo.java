package parqueadero.reporte;

public class TipoVehiculo {

    private final String codigo;
    private final String etiqueta;

    public TipoVehiculo(String codigo, String etiqueta) {
        this.codigo = codigo;
        this.etiqueta = etiqueta;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}
