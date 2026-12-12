// Ejecuta ejemplos de reservas con la política vigente.
public class Main {
    public static void main(String[] args) {
        ServicioReservas servicio = new ServicioReservas();
        servicio.procesar(new Reserva("salon", 2, true));
        servicio.procesar(new Reserva("laboratorio", 1, false));
        servicio.procesar(new Reserva("auditorio", 2, true));
    }
}
