package domain.ports.outbound;

import domain.model.Reserva;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para el repositorio de reservas
 */
public interface ReservaRepository {
    
    /**
     * Guarda una reserva
     * @param reserva Reserva a guardar
     * @return Reserva guardada
     */
    Reserva guardar(Reserva reserva);
    
    /**
     * Busca una reserva por ID
     * @param id ID de la reserva
     * @return Optional con la reserva si existe
     */
    Optional<Reserva> buscarPorId(String id);
    
    /**
     * Obtiene todas las reservas
     * @return Lista de todas las reservas
     */
    List<Reserva> obtenerTodos();
    
    /**
     * Busca reservas por pasajero
     * @param pasajeroId ID del pasajero
     * @return Lista de reservas del pasajero
     */
    List<Reserva> buscarPorPasajero(String pasajeroId);
    
    /**
     * Busca reservas por vuelo
     * @param vueloId ID del vuelo
     * @return Lista de reservas del vuelo
     */
    List<Reserva> buscarPorVuelo(String vueloId);
    
    /**
     * Actualiza una reserva existente
     * @param reserva Reserva con datos actualizados
     * @return Reserva actualizada
     */
    Reserva actualizar(Reserva reserva);
    
    /**
     * Elimina una reserva
     * @param id ID de la reserva a eliminar
     */
    void eliminar(String id);
}
