package infrastructure.csv;

import domain.model.ServicioAdicional;
import domain.model.Reserva;
import domain.ports.outbound.ReservaRepository;
import domain.utils.enums.EstadoReserva;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adaptador CSV para el repositorio de reservas
 */
public class ReservaCsvRepository extends CsvRepository<Reserva> implements ReservaRepository {
    
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    private final ServicioAdicionalCsvRepository servicioRepository;
    
    public ReservaCsvRepository(String filePath, ServicioAdicionalCsvRepository servicioRepository) {
        super(filePath);
        this.servicioRepository = servicioRepository;
    }
    
    @Override
    protected void escribirEncabezado() throws IOException {
        // El encabezado se escribe en obtenerEncabezado()
    }
    
    @Override
    protected String obtenerEncabezado() {
        return "id,pasajeroId,vueloId,asientoId,fechaReserva,estado,montoTotal,descuentoAplicado,checkInRealizado,serviciosIds";
    }
    
    @Override
    protected Reserva lineaAEntidad(String linea) {
        String[] campos = dividirLinea(linea);
        
        Reserva reserva = new Reserva(
            campos[0], // id
            campos[1], // pasajeroId
            campos[2], // vueloId
            campos[3], // asientoId
            LocalDateTime.parse(campos[4], FORMATTER), // fechaReserva
            Double.parseDouble(campos[6]) // montoTotal
        );
        
        reserva.setEstado(EstadoReserva.valueOf(campos[5]));
        reserva.setDescuentoAplicado(Double.parseDouble(campos[7]));
        
        if (Boolean.parseBoolean(campos[8])) {
            try {
                reserva.realizarCheckIn();
            } catch (IllegalStateException e) {
                // Ignorar si ya está realizado
            }
        }
        
        // Cargar servicios adicionales
        if (campos.length > 9 && !campos[9].isEmpty()) {
            String[] serviciosIds = campos[9].split(";");
            List<ServicioAdicional> servicios = new ArrayList<>();
            for (String servicioId : serviciosIds) {
                servicioRepository.buscarPorId(servicioId.trim())
                    .ifPresent(servicios::add);
            }
            reserva.setServiciosAdicionales(servicios);
        }
        
        return reserva;
    }
    
    @Override
    protected String entidadALinea(Reserva reserva) {
        // Convertir servicios a IDs separados por punto y coma
        String serviciosIds = reserva.getServiciosAdicionales().stream()
            .map(ServicioAdicional::getId)
            .collect(Collectors.joining(";"));
        
        return String.join(separator,
            escapar(reserva.getId()),
            escapar(reserva.getPasajeroId()),
            escapar(reserva.getVueloId()),
            escapar(reserva.getAsientoId()),
            reserva.getFechaReserva().format(FORMATTER),
            reserva.getEstado().name(),
            String.valueOf(reserva.getMontoTotal()),
            String.valueOf(reserva.getDescuentoAplicado()),
            String.valueOf(reserva.isCheckInRealizado()),
            escapar(serviciosIds)
        );
    }
    
    @Override
    protected String obtenerId(Reserva reserva) {
        return reserva.getId();
    }
    
    @Override
    public Reserva guardar(Reserva reserva) {
        return super.guardar(reserva);
    }
    
    @Override
    public Optional<Reserva> buscarPorId(String id) {
        return leerTodos().stream()
            .filter(r -> r.getId().equals(id))
            .findFirst();
    }
    
    @Override
    public List<Reserva> obtenerTodos() {
        return leerTodos();
    }
    
    @Override
    public List<Reserva> buscarPorPasajero(String pasajeroId) {
        return leerTodos().stream()
            .filter(r -> r.getPasajeroId().equals(pasajeroId))
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Reserva> buscarPorVuelo(String vueloId) {
        return leerTodos().stream()
            .filter(r -> r.getVueloId().equals(vueloId))
            .collect(Collectors.toList());
    }
    
    @Override
    public Reserva actualizar(Reserva reserva) {
        return super.actualizar(reserva);
    }
    
    @Override
    public void eliminar(String id) {
        super.eliminar(id);
    }
}
