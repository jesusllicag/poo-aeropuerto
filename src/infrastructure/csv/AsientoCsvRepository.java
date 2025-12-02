package infrastructure.csv;

import domain.utils.enums.ClaseAsiento;
import domain.model.Asiento;
import domain.ports.outbound.AsientoRepository;
import domain.utils.enums.EstadoAsiento;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adaptador CSV para el repositorio de asientos
 */
public class AsientoCsvRepository extends CsvRepository<Asiento> implements AsientoRepository {
    
    public AsientoCsvRepository(String filePath) {
        super(filePath);
    }
    
    @Override
    protected void escribirEncabezado() throws IOException {
        // El encabezado se escribe en obtenerEncabezado()
    }
    
    @Override
    protected String obtenerEncabezado() {
        return "id,vueloId,numero,clase,estado,precioAdicional";
    }
    
    @Override
    protected Asiento lineaAEntidad(String linea) {
        String[] campos = dividirLinea(linea);
        
        Asiento asiento = new Asiento(
            campos[0], // id
            campos[1], // vueloId
            campos[2], // numero
            ClaseAsiento.valueOf(campos[3]), // clase
            Double.parseDouble(campos[5]) // precioAdicional
        );
        
        asiento.setEstado(EstadoAsiento.valueOf(campos[4]));
        
        return asiento;
    }
    
    @Override
    protected String entidadALinea(Asiento asiento) {
        return String.join(separator,
            escapar(asiento.getId()),
            escapar(asiento.getVueloId()),
            escapar(asiento.getNumero()),
            asiento.getClase().name(),
            asiento.getEstado().name(),
            String.valueOf(asiento.getPrecioAdicional())
        );
    }
    
    @Override
    protected String obtenerId(Asiento asiento) {
        return asiento.getId();
    }
    
    @Override
    public Asiento guardar(Asiento asiento) {
        return super.guardar(asiento);
    }
    
    @Override
    public Optional<Asiento> buscarPorId(String id) {
        return leerTodos().stream()
            .filter(a -> a.getId().equals(id))
            .findFirst();
    }
    
    @Override
    public List<Asiento> obtenerTodos() {
        return leerTodos();
    }
    
    @Override
    public List<Asiento> buscarPorVuelo(String vueloId) {
        return leerTodos().stream()
            .filter(a -> a.getVueloId().equals(vueloId))
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Asiento> buscarDisponiblesPorVuelo(String vueloId) {
        return leerTodos().stream()
            .filter(a -> a.getVueloId().equals(vueloId))
            .filter(Asiento::estaDisponible)
            .collect(Collectors.toList());
    }
    
    @Override
    public Asiento actualizar(Asiento asiento) {
        return super.actualizar(asiento);
    }
    
    @Override
    public void eliminar(String id) {
        super.eliminar(id);
    }
}
