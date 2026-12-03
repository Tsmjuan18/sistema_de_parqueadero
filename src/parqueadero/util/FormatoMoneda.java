package parqueadero.util;

import java.util.Locale;

public final class FormatoMoneda {

    private FormatoMoneda() {
    }

    public static String formatear(double valor) {
        return String.format(Locale.ROOT, "$%,.0f", valor).replace(',', '.');
    }
}
