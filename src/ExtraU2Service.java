public class ExtraU2Service {

    public static boolean esFolioValido(String folio) {
        // TODO:
        // - null o en blanco -> false
        // - longitud exacta 6
        return false;
    }

    public static boolean esTipoValido(int tipo) {
        // TODO: 1..3
        return false;
    }

    public static boolean esSeveridadValida(int sev) {
        // TODO: 1..5
        return false;
    }

    public static boolean esMinutoValido(int min) {
        // TODO: 5..240
        return false;
    }

    public static String prioridad(int sev) {
        // TODO:
        // P1 si sev == 5
        // P2 si sev == 3 o 4
        // P3 si sev == 1 o 2
        return "";
    }

    public static String clasificarTiempo(int min) {
        // TODO:
        // CORTO <= 30
        // MEDIO 31..120
        // LARGO > 120
        return "";
    }

    public static boolean esAlertaCritica(int tipo, int sev, boolean visita) {
        // TODO: tipo Red (1) y sev==5 y visita==true
        return false;
    }
}
