package domain.utils.enums;

/**
 * Enumeración que representa los estados posibles de un vuelo
 */
public enum EstadoVuelo {
    PROGRAMADO("Programado"),
    EN_ABORDAJE("En Abordaje"),
    EN_VUELO("En Vuelo"),
    ATERRIZADO("Aterrizado"),
    CANCELADO("Cancelado"),
    RETRASADO("Retrasado");

    private final String descripcion;

    EstadoVuelo(String descripcion) {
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
