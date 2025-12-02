package domain.ports.inbound;

/**
 * Puerto de entrada para los casos de uso de check-in
 */
public interface CheckInUseCase {
    
    /**
     * Realiza el check-in de una reserva
     * @param reservaId ID de la reserva
     * @return true si el check-in fue exitoso
     */
    boolean realizarCheckIn(String reservaId);
    
    /**
     * Verifica si una reserva puede hacer check-in
     * @param reservaId ID de la reserva
     * @return true si puede hacer check-in
     */
    boolean puedeRealizarCheckIn(String reservaId);
    
    /**
     * Obtiene el estado del check-in de una reserva
     * @param reservaId ID de la reserva
     * @return true si ya realizó check-in
     */
    boolean consultarEstadoCheckIn(String reservaId);
}
