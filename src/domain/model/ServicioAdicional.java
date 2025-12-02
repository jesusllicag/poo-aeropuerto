package domain.model;

import java.util.Objects;

import domain.utils.enums.TipoServicio;

/**
 * Entidad del dominio que representa un servicio adicional
 */
public class ServicioAdicional {
    private String id;
    private String nombre;
    private String descripcion;
    private double precio;
    private TipoServicio tipo;

    public ServicioAdicional(
        String id, 
        String nombre, 
        String descripcion,
        double precio, 
        TipoServicio tipo
    ) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.tipo = tipo;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public TipoServicio getTipo() {
        return tipo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ServicioAdicional that = (ServicioAdicional) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("%s - $%.2f (%s)", nombre, precio, tipo);
    }
}
