package parqueadero.modelo;

import java.time.LocalDateTime;

public class Registro {

    public String identificador;
    public String tipo;
    public Vehiculo vehiculo;
    public Cliente cliente;
    public LocalDateTime horaEntrada;
    public LocalDateTime horaSalida;
    public double valor;
    public String medioPago;
    public String referencia;
    public boolean activo;
}
