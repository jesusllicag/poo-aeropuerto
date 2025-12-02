package domain.model;

import java.util.Objects;

import domain.utils.enums.ClaseAsiento;
import domain.utils.enums.EstadoAsiento;

/**
 * Entidad del dominio que representa un asiento en un vuelo
 */
public class Asiento {
    private String id;
    private String vueloId;
    private String numero;
    private ClaseAsiento clase;
    private EstadoAsiento estado;
    private double precioAdicional;

    public Asiento(String id, String vueloId, String numero, ClaseAsiento clase, double precioAdicional) {
        this.id = id;
        this.vueloId = vueloId;
        this.numero = numero;
        this.clase = clase;
        this.estado = EstadoAsiento.DISPONIBLE;
        this.precioAdicional = precioAdicional;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getVueloId() {
        return vueloId;
    }

    public String getNumero() {
        return numero;
    }

    public ClaseAsiento getClase() {
        return clase;
    }

    public EstadoAsiento getEstado() {
        return estado;
    }

    public double getPrecioAdicional() {
        return precioAdicional;
    }

    // Setters
    public void setEstado(EstadoAsiento estado) {
        this.estado = estado;
    }

    // Métodos de negocio
    public void reservar() {
        if (this.estado != EstadoAsiento.DISPONIBLE) {
            throw new IllegalStateException("El asiento no está disponible");
        }
        this.estado = EstadoAsiento.RESERVADO;
    }

    public void liberar() {
        this.estado = EstadoAsiento.DISPONIBLE;
    }

    public boolean estaDisponible() {
        return this.estado.name().equals(EstadoAsiento.DISPONIBLE.name());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Asiento asiento = (Asiento) o;
        return Objects.equals(id, asiento.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Asiento{%s, clase: %s, estado: %s}", numero, clase, estado);
    }
}
