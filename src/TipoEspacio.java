// Espacios reservables y su tarifa por hora. Agregar un espacio es agregar una constante.
public enum TipoEspacio {
    SALON("salon", 10000),
    LABORATORIO("laboratorio", 20000),
    AUDITORIO("auditorio", 30000);

    private final String nombre;
    private final int tarifaPorHora;

    TipoEspacio(String nombre, int tarifaPorHora) {
        this.nombre = nombre;
        this.tarifaPorHora = tarifaPorHora;
    }

    public int tarifaPorHora() {
        return tarifaPorHora;
    }

    public String nombre() {
        return nombre;
    }

    // Traduce el texto recibido en la reserva; rechaza espacios que no existen.
    public static TipoEspacio desde(String nombre) {
        for (TipoEspacio tipo : values()) {
            if (tipo.nombre.equals(nombre)) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Espacio no disponible");
    }
}
