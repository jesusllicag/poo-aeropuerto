package domain.model;

import java.util.Objects;

import domain.utils.enums.TipoPasajero;

/**
 * Entidad del dominio que representa un pasajero
 */
public class Pasajero {
    private String id;
    private String nombre;
    private String apellido;
    private String documento;
    private String email;
    private String telefono;
    private double millasAcumuladas;
    private TipoPasajero tipo;

    public Pasajero(
        String id, 
        String nombre, 
        String apellido, 
        String documento, 
        String email, 
        String telefono
    ) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.documento = documento;
        this.email = email;
        this.telefono = telefono;
        this.millasAcumuladas = 0.0;
        this.tipo = TipoPasajero.REGULAR;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getDocumento() {
        return documento;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    public double getMillasAcumuladas() {
        return millasAcumuladas;
    }

    public TipoPasajero getTipo() {
        return tipo;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    // Setters
    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setTipo(TipoPasajero tipo) {
        this.tipo = tipo;
    }

    // Métodos de negocio
    public void acumularMillas(double millas) {
        if (millas < 0) {
            throw new IllegalArgumentException("Las millas no pueden ser negativas");
        }
        this.millasAcumuladas += millas;
        actualizarTipoPasajero();
    }

    public boolean canjearMillas(double millas) {
        if (millas < 0) {
            throw new IllegalArgumentException("Las millas no pueden ser negativas");
        }
        if (this.millasAcumuladas >= millas) {
            this.millasAcumuladas -= millas;
            actualizarTipoPasajero();
            return true;
        }
        return false;
    }

    private void actualizarTipoPasajero() {
        this.tipo = TipoPasajero.obtenerPorMillas(millasAcumuladas);
    }

    public double calcularDescuentoPorTipo() {
        return tipo.getDescuento();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pasajero pasajero = (Pasajero) o;
        return Objects.equals(id, pasajero.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Pasajero{%s, documento: %s, tipo: %s, millas: %.0f}", 
            getNombreCompleto(), documento, tipo, millasAcumuladas);
    }

    
}
