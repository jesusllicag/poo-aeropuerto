package domain.services;

import domain.model.Pasajero;
import domain.model.Reserva;
import domain.ports.inbound.ProgramaMillasUseCase;
import domain.ports.outbound.PasajeroRepository;
import domain.ports.outbound.ReservaRepository;

import java.util.UUID;

/**
 * Servicio de dominio que implementa los casos de uso del programa de millas
 */
public class ProgramaMillasService implements ProgramaMillasUseCase {
    
    private final PasajeroRepository pasajeroRepository;
    private final ReservaRepository reservaRepository;
    private static final double TASA_CONVERSION_MILLAS = 0.01; // 1 milla = $0.01
    private static final double MILLAS_POR_DOLAR = 1.0; // 1 dólar = 1 milla
    
    public ProgramaMillasService(PasajeroRepository pasajeroRepository,
                                ReservaRepository reservaRepository) {
        this.pasajeroRepository = pasajeroRepository;
        this.reservaRepository = reservaRepository;
    }
    
    @Override
    public double canjearMillasPorDescuento(String pasajeroId, String reservaId, double millasACanjear) {
        // Buscar el pasajero
        Pasajero pasajero = pasajeroRepository.buscarPorId(pasajeroId)
            .orElseThrow(() -> new IllegalArgumentException("Pasajero no encontrado"));
        
        // Buscar la reserva
        Reserva reserva = reservaRepository.buscarPorId(reservaId)
            .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada"));
        
        // Validar que la reserva pertenezca al pasajero
        if (!reserva.getPasajeroId().equals(pasajeroId)) {
            throw new IllegalArgumentException("La reserva no pertenece al pasajero");
        }
        
        // Validar que tenga suficientes millas
        if (pasajero.getMillasAcumuladas() < millasACanjear) {
            throw new IllegalStateException("No tiene suficientes millas para canjear");
        }
        
        // Calcular el descuento
        double descuento = millasACanjear * TASA_CONVERSION_MILLAS;
        
        // Validar que el descuento no exceda el monto de la reserva
        if (descuento > reserva.getMontoTotal()) {
            descuento = reserva.getMontoTotal();
            millasACanjear = descuento / TASA_CONVERSION_MILLAS;
        }
        
        // Canjear las millas
        if (pasajero.canjearMillas(millasACanjear)) {
            pasajeroRepository.actualizar(pasajero);
            
            // Aplicar el descuento a la reserva
            reserva.aplicarDescuento(descuento);
            reservaRepository.actualizar(reserva);
            
            return descuento;
        }
        
        return 0.0;
    }
    
    @Override
    public double acumularMillas(String pasajeroId, double montoReserva) {
        // Buscar el pasajero
        Pasajero pasajero = pasajeroRepository.buscarPorId(pasajeroId)
            .orElseThrow(() -> new IllegalArgumentException("Pasajero no encontrado"));
        
        // Calcular millas a acumular
        double millasAAcumular = montoReserva * MILLAS_POR_DOLAR;
        
        // Acumular las millas
        pasajero.acumularMillas(millasAAcumular);
        pasajeroRepository.actualizar(pasajero);
        
        return millasAAcumular;
    }
    
    @Override
    public double consultarSaldoMillas(String pasajeroId) {
        Pasajero pasajero = pasajeroRepository.buscarPorId(pasajeroId)
            .orElseThrow(() -> new IllegalArgumentException("Pasajero no encontrado"));
        
        return pasajero.getMillasAcumuladas();
    }
    
    @Override
    public Pasajero obtenerPasajero(String pasajeroId) {
        return pasajeroRepository.buscarPorId(pasajeroId)
            .orElseThrow(() -> new IllegalArgumentException("Pasajero no encontrado"));
    }
    
    @Override
    public Pasajero registrarPasajero(String nombre, String apellido, String documento, 
                                     String email, String telefono) {
        // Validar que no exista un pasajero con el mismo documento
        if (pasajeroRepository.buscarPorDocumento(documento).isPresent()) {
            throw new IllegalArgumentException("Ya existe un pasajero con ese documento");
        }
        
        // Crear el pasajero
        String id = UUID.randomUUID().toString();
        Pasajero pasajero = new Pasajero(id, nombre, apellido, documento, email, telefono);
        
        return pasajeroRepository.guardar(pasajero);
    }
}
