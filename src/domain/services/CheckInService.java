package domain.services;

import domain.model.Reserva;
import domain.model.Vuelo;
import domain.ports.inbound.CheckInUseCase;
import domain.ports.outbound.ReservaRepository;
import domain.ports.outbound.VueloRepository;
import domain.utils.enums.EstadoReserva;

import java.time.LocalDateTime;

/**
 * Servicio de dominio que implementa los casos de uso de check-in
 */
public class CheckInService implements CheckInUseCase {
    
    private final ReservaRepository reservaRepository;
    private final VueloRepository vueloRepository;
    private static final int HORAS_ANTICIPACION_CHECK_IN = 24;
    private static final int HORAS_MINIMAS_CHECK_IN = 2;
    
    public CheckInService(ReservaRepository reservaRepository, VueloRepository vueloRepository) {
        this.reservaRepository = reservaRepository;
        this.vueloRepository = vueloRepository;
    }
    
    @Override
    public boolean realizarCheckIn(String reservaId) {
        // Buscar la reserva
        Reserva reserva = reservaRepository.buscarPorId(reservaId)
            .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada"));
        
        // Validar que puede hacer check-in
        if (!puedeRealizarCheckIn(reservaId)) {
            throw new IllegalStateException("No se puede realizar el check-in en este momento");
        }
        
        // Realizar el check-in
        try {
            reserva.realizarCheckIn();
            reservaRepository.actualizar(reserva);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    @Override
    public boolean puedeRealizarCheckIn(String reservaId) {
        // Buscar la reserva
        Reserva reserva = reservaRepository.buscarPorId(reservaId)
            .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada"));
        System.out.println("Reserva: " + reserva.toString());

        // Validar estado de la reserva
        if (!reserva.getEstado().name().equalsIgnoreCase(EstadoReserva.CONFIRMADA.name())) {
            return false;
        }

        System.out.println("Estado de la reserva es CONFIRMADA");
        
        // Validar que no haya hecho check-in ya
        if (reserva.isCheckInRealizado()) {
            return false;
        }
        
        System.out.println("Check-in no realizado aún");

        // Buscar el vuelo
        Vuelo vuelo = vueloRepository.buscarPorId(reserva.getVueloId())
            .orElseThrow(() -> new IllegalArgumentException("Vuelo no encontrado"));
        
        // Validar ventana de tiempo para check-in (24 horas antes hasta 2 horas antes del vuelo)
        LocalDateTime ahora = LocalDateTime.now();
        LocalDateTime inicioCheckIn = vuelo.getFechaSalida().minusHours(HORAS_ANTICIPACION_CHECK_IN);
        LocalDateTime finCheckIn = vuelo.getFechaSalida().minusHours(HORAS_MINIMAS_CHECK_IN);
        System.out.println("Ahora: " + ahora);
        System.out.println("Inicio check-in: " + inicioCheckIn);
        System.out.println("Fin check-in: " + finCheckIn);
        System.out.println("Puede realizar check-in: " + (ahora.isAfter(inicioCheckIn) && ahora.isBefore(finCheckIn)));
        return ahora.isAfter(inicioCheckIn) && ahora.isBefore(finCheckIn);
    }
    
    @Override
    public boolean consultarEstadoCheckIn(String reservaId) {
        Reserva reserva = reservaRepository.buscarPorId(reservaId)
            .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada"));
        
        return reserva.isCheckInRealizado();
    }
}
