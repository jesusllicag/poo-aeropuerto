package domain.utils.enums;

/**
 * Enumeración que representa las clases de asientos disponibles en los vuelos
 */
public enum ClaseAsiento {
    ECONOMICA("Económica", 0.0),
    EJECUTIVA("Ejecutiva", 150.0),
    PRIMERA_CLASE("Primera Clase", 350.0);

    private final String descripcion;
    private final double precioAdicional;

    ClaseAsiento(String descripcion, double precioAdicional) {
        this.descripcion = descripcion;
        this.precioAdicional = precioAdicional;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecioAdicional() {
        return precioAdicional;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
