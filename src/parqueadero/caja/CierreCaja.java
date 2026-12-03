package parqueadero.caja;

import java.util.List;
import java.util.Locale;

import parqueadero.pago.MedioPago;
import parqueadero.util.FormatoMoneda;

public class CierreCaja {

    private List<MedioPago> medios;

    public CierreCaja(List<MedioPago> medios) {
        this.medios = medios;
    }

    public void imprimir() {
        double total = 0;
        System.out.println("======= CIERRE DE CAJA =======");
        for (MedioPago medio : medios) {
            total = total + medio.getTotal();
            System.out.println(String.format(Locale.ROOT, "%-9s %s",
                    medio.getEtiqueta() + ":", FormatoMoneda.formatear(medio.getTotal())));
        }
        System.out.println(String.format(Locale.ROOT, "%-9s %s",
                "Total:", FormatoMoneda.formatear(total)));
        System.out.println("==============================");
        System.out.println();
        for (MedioPago medio : medios) {
            medio.reiniciar();
        }
    }
}
