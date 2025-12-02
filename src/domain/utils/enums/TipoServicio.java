package domain.utils.enums;

/**
 * Enumeración que representa los tipos de servicios adicionales
 */
public enum TipoServicio {
    EQUIPAJE_EXTRA("Equipaje Extra"),
    COMIDA("Comida"),
    BEBIDA("Bebida"),
    ENTRETENIMIENTO("Entretenimiento"),
    WIFI("WiFi"),
    ASIENTO_PREMIUM("Asiento Premium"),
    PRIORIDAD_ABORDAJE("Prioridad de Abordaje");

    private final String descripcion;

    TipoServicio(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
