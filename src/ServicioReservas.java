// Orquesta una reserva: valida, calcula el valor y simula el registro y la confirmación.
// Las tarifas viven en TipoEspacio y el descuento en PoliticaDescuento.
public class ServicioReservas {
    private final PoliticaDescuento politicaDescuento = new PoliticaDescuento();

    public int procesar(Reserva reserva) {
        int total = calcularTotal(reserva);
        System.out.println("Registro simulado: " + reserva.espacio);
        System.out.println("Confirmación simulada: $" + total);
        return total;
    }

    // Cálculo sin efectos secundarios: costo base (tarifa x horas) y luego descuento.
    public int calcularTotal(Reserva reserva) {
        if (reserva.horas <= 0) {
            throw new IllegalArgumentException("La duración debe ser positiva");
        }
        TipoEspacio tipo = TipoEspacio.desde(reserva.espacio);
        int costoBase = tipo.tarifaPorHora() * reserva.horas;
        return politicaDescuento.aplicar(costoBase, reserva);
    }
}
