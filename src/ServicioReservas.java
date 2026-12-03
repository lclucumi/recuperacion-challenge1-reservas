// Procesa reservas: calcula el valor y simula el registro y la confirmación.
// Examina sus responsabilidades antes de decidir cómo cambiar el diseño.
public class ServicioReservas {
    public int procesar(Reserva reserva) {
        if (reserva.horas <= 0) {
            throw new IllegalArgumentException("La duración debe ser positiva");
        }
        int tarifa;
        if ("salon".equals(reserva.espacio)) {
            tarifa = 10000;
        } else if ("laboratorio".equals(reserva.espacio)) {
            tarifa = 20000;
        } else {
            throw new IllegalArgumentException("Espacio no disponible");
        }
        int total = tarifa * reserva.horas;
        System.out.println("Registro simulado: " + reserva.espacio);
        System.out.println("Confirmación simulada: $" + total);
        return total;
    }
}
