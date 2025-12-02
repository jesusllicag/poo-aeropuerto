package domain.utils.enums;

public enum TipoPasajero {
    REGULAR("Regular", 0.0, 0),
    FRECUENTE("Frecuente", 0.05, 20000),
    VIP("VIP", 0.10, 50000);

    private final String nombre;
    private final double descuento;
    private final double millasMinimas;

    TipoPasajero(String nombre, double descuento, double millasMinimas) {
        this.nombre = nombre;
        this.descuento = descuento;
        this.millasMinimas = millasMinimas;
    }

    public String getNombre() {
        return nombre;
    }

    public double getDescuento() {
        return descuento;
    }

    public double getMillasMinimas() {
        return millasMinimas;
    }

    /**
     * Determina el tipo de pasajero según las millas acumuladas
     */
    public static TipoPasajero obtenerPorMillas(double millas) {
        if (millas >= VIP.millasMinimas) {
            return VIP;
        } else if (millas >= FRECUENTE.millasMinimas) {
            return FRECUENTE;
        }
        return REGULAR;
    }

    @Override
    public String toString() {
        return nombre;
    }
}