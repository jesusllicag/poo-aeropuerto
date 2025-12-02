package infrastructure.csv;

import domain.model.Vuelo;
import domain.model.Asiento;
import domain.ports.outbound.AsientoRepository;
import domain.ports.outbound.VueloRepository;
import domain.utils.enums.EstadoVuelo;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adaptador CSV para el repositorio de vuelos
 */
public class VueloCsvRepository extends CsvRepository<Vuelo> implements VueloRepository {
    
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    private AsientoRepository asientoRepository;
    
    public VueloCsvRepository(String filePath) {
        super(filePath);
    }
    
    /**
     * Establece el repositorio de asientos para cargar la relación
     * @param asientoRepository Repositorio de asientos
     */
    public void setAsientoRepository(AsientoRepository asientoRepository) {
        this.asientoRepository = asientoRepository;
    }
    
    @Override
    protected void escribirEncabezado() throws IOException {
        // El encabezado se escribe en obtenerEncabezado()
    }
    
    @Override
    protected String obtenerEncabezado() {
        return "id,numeroVuelo,origen,destino,fechaSalida,fechaLlegada,capacidadTotal,precioBase,estado";
    }
    
    @Override
    protected Vuelo lineaAEntidad(String linea) {
        String[] campos = dividirLinea(linea);

        Vuelo vuelo = new Vuelo(
            campos[0], // id
            campos[1], // numeroVuelo
            campos[2], // origen
            campos[3], // destino
            LocalDateTime.parse(campos[4], FORMATTER), // fechaSalida
            LocalDateTime.parse(campos[5], FORMATTER), // fechaLlegada
            Integer.parseInt(campos[6]), // capacidadTotal
            Double.parseDouble(campos[7]) // precioBase
        );
        
        vuelo.setEstado(EstadoVuelo.valueOf(campos[8]));
        
        // Cargar asientos del vuelo si el repositorio está disponible
        if (asientoRepository != null) {
            List<Asiento> asientos = asientoRepository.buscarPorVuelo(vuelo.getId());
            vuelo.setAsientos(asientos);
        }
        
        return vuelo;
    }
    
    @Override
    protected String entidadALinea(Vuelo vuelo) {
        return String.join(separator,
            escapar(vuelo.getId()),
            escapar(vuelo.getNumeroVuelo()),
            escapar(vuelo.getOrigen()),
            escapar(vuelo.getDestino()),
            vuelo.getFechaSalida().format(FORMATTER),
            vuelo.getFechaLlegada().format(FORMATTER),
            String.valueOf(vuelo.getCapacidadTotal()),
            String.valueOf(vuelo.getPrecioBase()),
            vuelo.getEstado().name()
        );
    }
    
    @Override
    protected String obtenerId(Vuelo vuelo) {
        return vuelo.getId();
    }
    
    @Override
    public Vuelo guardar(Vuelo vuelo) {
        return super.guardar(vuelo);
    }
    
    @Override
    public Optional<Vuelo> buscarPorId(String id) {
        return leerTodos().stream()
            .filter(v -> v.getId().equals(id))
            .findFirst();
    }
    
    @Override
    public List<Vuelo> obtenerTodos() {
        return leerTodos();
    }
    
    @Override
    public List<Vuelo> buscarPorOrigenYDestino(String origen, String destino) {
        
        return leerTodos().stream()
            .filter(v -> v.getOrigen().trim().toLowerCase().equals(origen.trim().toLowerCase()) 
                      && v.getDestino().trim().toLowerCase().equals(destino.trim().toLowerCase()))
            .collect(Collectors.toList());
    }
    
    @Override
    public void eliminar(String id) {
        super.eliminar(id);
    }
    
    @Override
    public Vuelo actualizar(Vuelo vuelo) {
        return super.actualizar(vuelo);
    }
}
