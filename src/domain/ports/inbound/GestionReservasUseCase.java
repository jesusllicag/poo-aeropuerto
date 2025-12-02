package domain.ports.inbound;

import domain.model.Reserva;
import domain.model.Vuelo;

import java.util.List;

/**
 * Puerto de entrada para los casos de uso de gestión de reservas
 */
public interface GestionReservasUseCase {
    
    /**
     * Compra un boleto de avión
     * @param pasajeroId ID del pasajero
     * @param vueloId ID del vuelo
     * @param claseAsiento Clase de asiento deseada
     * @return Reserva creada
     */
    Reserva comprarBoleto(String pasajeroId, String vueloId, String claseAsiento);
    
    /**
     * Reasigna un asiento de una reserva existente
     * @param reservaId ID de la reserva
     * @param nuevoAsientoId ID del nuevo asiento
     * @return Reserva actualizada
     */
    Reserva reasignarAsiento(String reservaId, String nuevoAsientoId);
    
    /**
     * Cancela una reserva
     * @param reservaId ID de la reserva a cancelar
     */
    void cancelarReserva(String reservaId);
    
    /**
     * Obtiene todas las reservas de un pasajero
     * @param pasajeroId ID del pasajero
     * @return Lista de reservas
     */
    List<Reserva> obtenerReservasPorPasajero(String pasajeroId);
    
    /**
     * Obtiene una reserva por su ID
     * @param reservaId ID de la reserva
     * @return Reserva encontrada
     */
    Reserva obtenerReservaPorId(String reservaId);
    
    /**
     * Busca vuelos disponibles
     * @param origen Ciudad de origen
     * @param destino Ciudad de destino
     * @return Lista de vuelos disponibles
     */
    List<Vuelo> buscarVuelosDisponibles(String origen, String destino);
}
