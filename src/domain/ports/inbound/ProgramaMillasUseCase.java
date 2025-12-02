package domain.ports.inbound;

import domain.model.Pasajero;

/**
 * Puerto de entrada para los casos de uso de programa de millas
 */
public interface ProgramaMillasUseCase {
    
    /**
     * Canjea millas por descuento en una reserva
     * @param pasajeroId ID del pasajero
     * @param reservaId ID de la reserva
     * @param millasACanjear Cantidad de millas a canjear
     * @return Descuento aplicado en monto
     */
    double canjearMillasPorDescuento(String pasajeroId, String reservaId, double millasACanjear);
    
    /**
     * Acumula millas para un pasajero basado en el valor de la reserva
     * @param pasajeroId ID del pasajero
     * @param montoReserva Monto de la reserva
     * @return Millas acumuladas
     */
    double acumularMillas(String pasajeroId, double montoReserva);
    
    /**
     * Consulta el saldo de millas de un pasajero
     * @param pasajeroId ID del pasajero
     * @return Saldo de millas
     */
    double consultarSaldoMillas(String pasajeroId);
    
    /**
     * Obtiene información completa del pasajero
     * @param pasajeroId ID del pasajero
     * @return Pasajero
     */
    Pasajero obtenerPasajero(String pasajeroId);
    
    /**
     * Registra un nuevo pasajero
     * @param nombre Nombre del pasajero
     * @param apellido Apellido del pasajero
     * @param documento Documento de identidad
     * @param email Email
     * @param telefono Teléfono
     * @return Pasajero registrado
     */
    Pasajero registrarPasajero(String nombre, String apellido, String documento, 
                               String email, String telefono);
}
