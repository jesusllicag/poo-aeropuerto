package domain.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import domain.model.Asiento;
import domain.utils.enums.EstadoVuelo;

/**
 * Entidad del dominio que representa un vuelo
 */
public class Vuelo {
    private String id;
    private String numeroVuelo;
    private String origen;
    private String destino;
    private LocalDateTime fechaSalida;
    private LocalDateTime fechaLlegada;
    private int capacidadTotal;
    private double precioBase;
    private EstadoVuelo estado;
    private List<Asiento> asientos;

    public Vuelo(
        String id, 
        String numeroVuelo, 
        String origen, 
        String destino, 
        LocalDateTime fechaSalida, 
        LocalDateTime fechaLlegada, 
        int capacidadTotal, 
        double precioBase
    ) {
        this.id = id;
        this.numeroVuelo = numeroVuelo;
        this.origen = origen;
        this.destino = destino;
        this.fechaSalida = fechaSalida;
        this.fechaLlegada = fechaLlegada;
        this.capacidadTotal = capacidadTotal;
        this.precioBase = precioBase;
        this.estado = EstadoVuelo.PROGRAMADO;
        this.asientos = new ArrayList<>();
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getNumeroVuelo() {
        return numeroVuelo;
    }

    public String getOrigen() {
        return origen;
    }

    public String getDestino() {
        return destino;
    }

    public LocalDateTime getFechaSalida() {
        return fechaSalida;
    }

    public LocalDateTime getFechaLlegada() {
        return fechaLlegada;
    }

    public int getCapacidadTotal() {
        return capacidadTotal;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public EstadoVuelo getEstado() {
        return estado;
    }

    public List<Asiento> getAsientos() {
        return new ArrayList<>(asientos);
    }

    // Setters
    public void setEstado(EstadoVuelo estado) {
        this.estado = estado;
    }

    public void setAsientos(List<Asiento> asientos) {
        this.asientos = asientos != null ? new ArrayList<>(asientos) : new ArrayList<>();
    }

    public void agregarAsiento(Asiento asiento) {
        this.asientos.add(asiento);
    }

    // Métodos de negocio
    public boolean tieneAsientosDisponibles() {
        return asientos.stream().anyMatch(Asiento::estaDisponible);
    }

    public long contarAsientosDisponibles() {
        return asientos.stream().filter(Asiento::estaDisponible).count();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vuelo vuelo = (Vuelo) o;
        return Objects.equals(id, vuelo.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Vuelo{%s, %s→%s, %s, asientos disponibles: %d/%d}", 
            numeroVuelo, origen, destino, fechaSalida, contarAsientosDisponibles(), capacidadTotal);
    }
}
