package domain.services;

import domain.model.ServicioAdicional;
import domain.model.Reserva;
import domain.ports.inbound.ServiciosAdicionalesUseCase;
import domain.ports.outbound.ReservaRepository;
import domain.ports.outbound.ServicioAdicionalRepository;

import java.util.List;

/**
 * Servicio de dominio que implementa los casos de uso de servicios adicionales
 */
public class ServiciosAdicionalesService implements ServiciosAdicionalesUseCase {
    
    private final ServicioAdicionalRepository servicioRepository;
    private final ReservaRepository reservaRepository;
    
    public ServiciosAdicionalesService(ServicioAdicionalRepository servicioRepository,
                                      ReservaRepository reservaRepository) {
        this.servicioRepository = servicioRepository;
        this.reservaRepository = reservaRepository;
    }
    
    @Override
    public boolean agregarServicioAReserva(String reservaId, String servicioId) {
        // Buscar la reserva
        Reserva reserva = reservaRepository.buscarPorId(reservaId)
            .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada"));
        
        // Buscar el servicio
        ServicioAdicional servicio = servicioRepository.buscarPorId(servicioId)
            .orElseThrow(() -> new IllegalArgumentException("Servicio adicional no encontrado"));
        
        // Validar que la reserva no esté cancelada
        if (reserva.getEstado() == domain.utils.enums.EstadoReserva.CANCELADA) {
            throw new IllegalStateException("No se pueden agregar servicios a una reserva cancelada");
        }
        
        // Agregar el servicio a la reserva
        try {
            reserva.agregarServicio(servicio);
            reservaRepository.actualizar(reserva);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    @Override
    public List<ServicioAdicional> obtenerServiciosDisponibles() {
        return servicioRepository.obtenerTodos();
    }
    
    @Override
    public List<ServicioAdicional> obtenerServiciosPorReserva(String reservaId) {
        Reserva reserva = reservaRepository.buscarPorId(reservaId)
            .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada"));
        
        return reserva.getServiciosAdicionales();
    }
}
