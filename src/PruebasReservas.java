// Programa de comprobación de los escenarios del enunciado. Termina con código 1 si alguno falla.
public class PruebasReservas {
    private static int fallos = 0;

    public static void main(String[] args) {
        ServicioReservas servicio = new ServicioReservas();

        esperarTotal(servicio, new Reserva("salon", 2, true), 17000);
        esperarTotal(servicio, new Reserva("laboratorio", 1, true), 20000);
        esperarTotal(servicio, new Reserva("auditorio", 2, false), 60000);
        esperarTotal(servicio, new Reserva("auditorio", 2, true), 51000);
        esperarTotal(servicio, new Reserva("salon", 2, false), 20000);
        esperarTotal(servicio, new Reserva("laboratorio", 2, true), 34000);
        esperarRechazo(servicio, new Reserva("salon", 0, true), "La duración debe ser positiva");
        esperarRechazo(servicio, new Reserva("piscina", 2, false), "Espacio no disponible");

        System.out.println(fallos == 0 ? "\nTodas las comprobaciones pasaron" : "\nFallos: " + fallos);
        if (fallos > 0) {
            System.exit(1);
        }
    }

    private static void esperarTotal(ServicioReservas servicio, Reserva r, int esperado) {
        int observado = servicio.procesar(r);
        informar(describir(r), "$" + esperado, "$" + observado, observado == esperado);
    }

    private static void esperarRechazo(ServicioReservas servicio, Reserva r, String mensaje) {
        String observado;
        try {
            observado = "$" + servicio.procesar(r);
        } catch (IllegalArgumentException e) {
            observado = "rechazo: " + e.getMessage();
        }
        String esperado = "rechazo: " + mensaje;
        informar(describir(r), esperado, observado, esperado.equals(observado));
    }

    private static String describir(Reserva r) {
        return r.espacio + ", " + r.horas + " h, " + (r.academica ? "académica" : "no académica");
    }

    private static void informar(String entrada, String esperado, String observado, boolean ok) {
        if (!ok) {
            fallos++;
        }
        System.out.println((ok ? "[OK]    " : "[FALLA] ") + entrada + " | esperado " + esperado + " | observado " + observado);
    }
}
