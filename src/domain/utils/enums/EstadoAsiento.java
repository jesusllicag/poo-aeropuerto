package domain.utils.enums;

/**
 * Enumeración que representa los estados posibles de un asiento
 */
public enum EstadoAsiento {
    DISPONIBLE("Disponible"),
    RESERVADO("Reservado"),
    OCUPADO("Ocupado"),
    BLOQUEADO("Bloqueado");

    private final String descripcion;

    EstadoAsiento(String descripcion) {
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
