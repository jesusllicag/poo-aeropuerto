package domain.ports.inbound;

import java.util.List;

import domain.model.ServicioAdicional;

/**
 * Puerto de entrada para los casos de uso de servicios adicionales
 */
public interface ServiciosAdicionalesUseCase {
    
    /**
     * Agrega un servicio adicional a una reserva
     * @param reservaId ID de la reserva
     * @param servicioId ID del servicio adicional
     * @return true si el servicio fue agregado exitosamente
     */
    boolean agregarServicioAReserva(String reservaId, String servicioId);
    
    /**
     * Obtiene todos los servicios adicionales disponibles
     * @return Lista de servicios adicionales
     */
    List<ServicioAdicional> obtenerServiciosDisponibles();
    
    /**
     * Obtiene los servicios adicionales de una reserva
     * @param reservaId ID de la reserva
     * @return Lista de servicios adicionales de la reserva
     */
    List<ServicioAdicional> obtenerServiciosPorReserva(String reservaId);
}
