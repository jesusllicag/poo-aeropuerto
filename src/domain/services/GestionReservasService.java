package domain.services;

import domain.utils.enums.ClaseAsiento;
import domain.model.Asiento;
import domain.model.Pasajero;
import domain.model.Reserva;
import domain.model.Vuelo;
import domain.ports.inbound.GestionReservasUseCase;
import domain.ports.outbound.*;
import domain.utils.enums.EstadoReserva;
import domain.utils.enums.EstadoVuelo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Servicio de dominio que implementa los casos de uso de gestión de reservas
 */
public class GestionReservasService implements GestionReservasUseCase {
    
    private final ReservaRepository reservaRepository;
    private final VueloRepository vueloRepository;
    private final AsientoRepository asientoRepository;
    private final PasajeroRepository pasajeroRepository;
    
    public GestionReservasService(
        ReservaRepository reservaRepository,
        VueloRepository vueloRepository,
        AsientoRepository asientoRepository,
        PasajeroRepository pasajeroRepository) {
        this.reservaRepository = reservaRepository;
        this.vueloRepository = vueloRepository;
        this.asientoRepository = asientoRepository;
        this.pasajeroRepository = pasajeroRepository;
    }
    
    @Override
    public Reserva comprarBoleto(String pasajeroId, String vueloId, String claseAsiento) {
        // Validar que el pasajero existe
        Pasajero pasajero = pasajeroRepository.buscarPorId(pasajeroId)
            .orElseThrow(() -> new IllegalArgumentException("Pasajero no encontrado"));
        
        // Validar que el vuelo existe
        Vuelo vuelo = vueloRepository.buscarPorId(vueloId)
            .orElseThrow(() -> new IllegalArgumentException("Vuelo no encontrado"));
        
        // Buscar asiento disponible de la clase solicitada
        ClaseAsiento claseRequerida = ClaseAsiento.valueOf(claseAsiento.toUpperCase().replace(" ", "_"));
        List<Asiento> asientosDisponibles = asientoRepository.buscarDisponiblesPorVuelo(vueloId)
            .stream()
            .filter(a -> a.getClase().name().equals(claseRequerida.name()))
            .collect(Collectors.toList());
        
        if (asientosDisponibles.isEmpty()) {
            throw new IllegalStateException("No hay asientos disponibles de la clase solicitada");
        }
        
        // Seleccionar el primer asiento disponible
        Asiento asiento = asientosDisponibles.get(0);
        
        // Calcular el monto total
        double montoTotal = vuelo.getPrecioBase() + asiento.getPrecioAdicional();
        
        // Aplicar descuento por tipo de pasajero
        double descuento = montoTotal * pasajero.calcularDescuentoPorTipo();
        montoTotal -= descuento;
        
        // Reservar el asiento
        asiento.reservar();
        asientoRepository.actualizar(asiento);
        
        // Crear la reserva
        String reservaId = UUID.randomUUID().toString();
        Reserva reserva = new Reserva(
            reservaId,
            pasajeroId,
            vueloId,
            asiento.getId(),
            LocalDateTime.now(),
            montoTotal
        );
        
        if (descuento > 0) {
            reserva.setDescuentoAplicado(descuento);
        }
        
        return reservaRepository.guardar(reserva);
    }
    
    @Override
    public Reserva reasignarAsiento(String reservaId, String nuevoAsientoId) {
        // Buscar la reserva
        Reserva reserva = reservaRepository.buscarPorId(reservaId)
            .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada"));
        
        // Validar que la reserva no esté cancelada
        if (reserva.getEstado() == EstadoReserva.CANCELADA) {
            throw new IllegalStateException("No se puede reasignar un asiento de una reserva cancelada");
        }
        
        // Buscar el nuevo asiento
        Asiento nuevoAsiento = asientoRepository.buscarPorId(nuevoAsientoId)
            .orElseThrow(() -> new IllegalArgumentException("Asiento no encontrado"));
        
        // Validar que el nuevo asiento esté disponible
        if (!nuevoAsiento.estaDisponible()) {
            throw new IllegalStateException("El asiento no está disponible");
        }
        
        // Validar que el nuevo asiento sea del mismo vuelo
        if (!nuevoAsiento.getVueloId().equals(reserva.getVueloId())) {
            throw new IllegalArgumentException("El asiento no pertenece al mismo vuelo");
        }
        
        // Liberar el asiento anterior
        Asiento asientoAnterior = asientoRepository.buscarPorId(reserva.getAsientoId())
            .orElseThrow(() -> new IllegalArgumentException("Asiento anterior no encontrado"));
        asientoAnterior.liberar();
        asientoRepository.actualizar(asientoAnterior);
        
        // Reservar el nuevo asiento
        nuevoAsiento.reservar();
        asientoRepository.actualizar(nuevoAsiento);
        
        // Actualizar la reserva
        reserva.setAsientoId(nuevoAsientoId);
        
        // Ajustar el monto si hay diferencia de precio
        double diferenciaPrecio = nuevoAsiento.getPrecioAdicional() - asientoAnterior.getPrecioAdicional();
        reserva.setMontoTotal(reserva.getMontoTotal() + diferenciaPrecio);
        
        return reservaRepository.actualizar(reserva);
    }
    
    @Override
    public void cancelarReserva(String reservaId) {
        // Buscar la reserva
        Reserva reserva = reservaRepository.buscarPorId(reservaId)
            .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada"));
        
        // Validar que la reserva no esté ya cancelada
        if (reserva.getEstado() == EstadoReserva.CANCELADA) {
            throw new IllegalStateException("La reserva ya está cancelada");
        }
        
        // Liberar el asiento
        Asiento asiento = asientoRepository.buscarPorId(reserva.getAsientoId())
            .orElseThrow(() -> new IllegalArgumentException("Asiento no encontrado"));
        asiento.liberar();
        asientoRepository.actualizar(asiento);
        
        // Cancelar la reserva
        reserva.cancelar();
        reservaRepository.actualizar(reserva);
    }
    
    @Override
    public List<Reserva> obtenerReservasPorPasajero(String pasajeroId) {
        return reservaRepository.buscarPorPasajero(pasajeroId);
    }
    
    @Override
    public Reserva obtenerReservaPorId(String reservaId) {
        return reservaRepository.buscarPorId(reservaId)
            .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada"));
    }
    
    @Override
    public List<Vuelo> buscarVuelosDisponibles(String origen, String destino) {
        List<Vuelo> vuelos = vueloRepository.buscarPorOrigenYDestino(origen, destino);

        // Filtrar solo vuelos programados con asientos disponibles
        return vuelos.stream()
            .filter(v -> v.getEstado().name().equals(EstadoVuelo.PROGRAMADO.name()))
            .filter(Vuelo::tieneAsientosDisponibles)
            .collect(Collectors.toList());
    }
}
