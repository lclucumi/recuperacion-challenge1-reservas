// Ejecuta ejemplos para observar el comportamiento de la versión inicial.
public class Main {
    public static void main(String[] args) {
        ServicioReservas servicio = new ServicioReservas();
        servicio.procesar(new Reserva("salon", 2, true));
        servicio.procesar(new Reserva("laboratorio", 1, false));
    }
}
