package domain.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import domain.model.ServicioAdicional;
import domain.utils.enums.EstadoReserva;

/**
 * Entidad del dominio que representa una reserva de vuelo
 */
public class Reserva {
    private String id;
    private String pasajeroId;
    private String vueloId;
    private String asientoId;
    private LocalDateTime fechaReserva;
    private EstadoReserva estado;
    private double montoTotal;
    private double descuentoAplicado;
    private boolean checkInRealizado;
    private List<ServicioAdicional> serviciosAdicionales;

    public Reserva(String id, String pasajeroId, String vueloId, String asientoId, 
                   LocalDateTime fechaReserva, double montoTotal) {
        this.id = id;
        this.pasajeroId = pasajeroId;
        this.vueloId = vueloId;
        this.asientoId = asientoId;
        this.fechaReserva = fechaReserva;
        this.estado = EstadoReserva.CONFIRMADA;
        this.montoTotal = montoTotal;
        this.descuentoAplicado = 0.0;
        this.checkInRealizado = false;
        this.serviciosAdicionales = new ArrayList<>();
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getPasajeroId() {
        return pasajeroId;
    }

    public String getVueloId() {
        return vueloId;
    }

    public String getAsientoId() {
        return asientoId;
    }

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }

    public EstadoReserva getEstado() {
        return estado;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    public double getDescuentoAplicado() {
        return descuentoAplicado;
    }

    public boolean isCheckInRealizado() {
        return checkInRealizado;
    }

    public List<ServicioAdicional> getServiciosAdicionales() {
        return new ArrayList<>(serviciosAdicionales);
    }

    // Setters
    public void setAsientoId(String asientoId) {
        this.asientoId = asientoId;
    }

    public void setEstado(EstadoReserva estado) {
        this.estado = estado;
    }

    public void setMontoTotal(double montoTotal) {
        this.montoTotal = montoTotal;
    }

    public void setDescuentoAplicado(double descuentoAplicado) {
        this.descuentoAplicado = descuentoAplicado;
    }

    public void setServiciosAdicionales(List<ServicioAdicional> servicios) {
        this.serviciosAdicionales = servicios != null ? new ArrayList<>(servicios) : new ArrayList<>();
    }

    // Métodos de negocio
    public void agregarServicio(ServicioAdicional servicio) {
        this.serviciosAdicionales.add(servicio);
        this.montoTotal += servicio.getPrecio();
    }

    public void realizarCheckIn() {
        if (this.estado != EstadoReserva.CONFIRMADA) {
            throw new IllegalStateException("Solo se puede hacer check-in de reservas confirmadas");
        }
        if (this.checkInRealizado) {
            throw new IllegalStateException("El check-in ya fue realizado");
        }
        this.checkInRealizado = true;
    }

    public void cancelar() {
        if (this.estado == EstadoReserva.CANCELADA) {
            throw new IllegalStateException("La reserva ya está cancelada");
        }
        this.estado = EstadoReserva.CANCELADA;
    }

    public double calcularMontoConServicios() {
        double montoServicios = serviciosAdicionales.stream()
            .mapToDouble(ServicioAdicional::getPrecio)
            .sum();
        return montoTotal + montoServicios;
    }

    public void aplicarDescuento(double descuento) {
        if (descuento < 0 || descuento > montoTotal) {
            throw new IllegalArgumentException("Descuento inválido");
        }
        this.descuentoAplicado = descuento;
        this.montoTotal -= descuento;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reserva reserva = (Reserva) o;
        return Objects.equals(id, reserva.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Reserva{id: %s, vuelo: %s, estado: %s, monto: $%.2f, check-in: %s}", 
            id, vueloId, estado, montoTotal, checkInRealizado ? "Sí" : "No");
    }
}
