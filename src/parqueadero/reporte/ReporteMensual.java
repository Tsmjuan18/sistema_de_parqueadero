package parqueadero.reporte;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import parqueadero.modelo.Registro;
import parqueadero.repositorio.RepositorioRegistros;
import parqueadero.util.FormatoMoneda;

public class ReporteMensual {

    private RepositorioRegistros repositorio;
    private List<TipoVehiculo> tipos;

    public ReporteMensual(RepositorioRegistros repositorio, List<TipoVehiculo> tipos) {
        this.repositorio = repositorio;
        this.tipos = tipos;
    }

    public void imprimir() {
        Map<String, Integer> conteos = new HashMap<>();
        double ingresos = 0;
        for (Registro registro : repositorio.listar()) {
            conteos.merge(registro.tipo, 1, Integer::sum);
            if (!registro.activo) {
                ingresos = ingresos + registro.valor;
            }
        }
        System.out.println("====== REPORTE MENSUAL =======");
        for (TipoVehiculo tipo : tipos) {
            int cantidad = conteos.getOrDefault(tipo.getCodigo(), 0);
            System.out.println(String.format(Locale.ROOT, "%-11s %s",
                    tipo.getEtiqueta() + ":", cantidad));
        }
        System.out.println(String.format(Locale.ROOT, "%-11s %s",
                "Ingresos:", FormatoMoneda.formatear(ingresos)));
        System.out.println("==============================");
        System.out.println();
    }
}
