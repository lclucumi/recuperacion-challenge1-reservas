// Datos necesarios para procesar una reserva de un espacio universitario.
public class Reserva {
    public final String espacio;
    public final int horas;
    public final boolean academica;

    public Reserva(String espacio, int horas, boolean academica) {
        this.espacio = espacio;
        this.horas = horas;
        this.academica = academica;
    }
}
