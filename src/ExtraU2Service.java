public class ExtraU2Service {

    public static boolean esFolioValido(String folio) {
        if (folio == null || folio.trim().isEmpty()) {
            return false;
        }
        return folio.length() == 6;
    }

    public static boolean esTipoValido(int tipo) {
        return tipo >= 1 && tipo <= 3;
    }

    public static boolean esSeveridadValida(int sev) {
        return sev >= 1 && sev <= 5;
    }

    public static boolean esMinutoValido(int min) {
        return min >= 5 && min <= 240;
    }

    public static String prioridad(int sev) {
        if (sev == 5) {
            return "P1";
        } else if (sev == 3 || sev == 4) {
            return "P2";
        } else if (sev == 1 || sev == 2) {
            return "P3";
        }
        return "";
    }

    public static String clasificarTiempo(int min) {
        if (min <= 30) {
            return "CORTO";
        } else if (min >= 31 && min <= 120) {
            return "MEDIO";
        } else {
            return "LARGO";
        }
    }

    public static boolean esAlertaCritica(int tipo, int sev, boolean visita) {
        return tipo == 1 && sev == 5 && visita;
    }
}