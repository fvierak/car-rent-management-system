package cl.unab.carrent.model;

import java.lang.System.Logger.Level;

final class MensajesModelo {

    private MensajesModelo() {
    }

    // Usa los mismos tipos de las vistas y los traduce a niveles de registro.
    static void emitir(Class<?> origen, String mensaje, int tipo) {
        Level nivel = switch (tipo) {
            case 0 -> Level.ERROR;
            case 2 -> Level.WARNING;
            default -> Level.INFO;
        };
        System.getLogger(origen.getName()).log(nivel, mensaje);
    }
}
