// Única regla de descuento: reservas académicas de dos o más horas pagan el 85 % del costo base.
public class PoliticaDescuento {
    static final int HORAS_MINIMAS = 2;
    static final int PORCENTAJE_DESCUENTO = 15;

    public int aplicar(int costoBase, Reserva reserva) {
        if (reserva.academica && reserva.horas >= HORAS_MINIMAS) {
            return costoBase - costoBase * PORCENTAJE_DESCUENTO / 100;
        }
        return costoBase;
    }
}
