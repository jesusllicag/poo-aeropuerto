package infrastructure.csv;

import domain.model.ServicioAdicional;
import domain.ports.outbound.ServicioAdicionalRepository;
import domain.utils.enums.TipoServicio;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

/**
 * Adaptador CSV para el repositorio de servicios adicionales
 */
public class ServicioAdicionalCsvRepository extends CsvRepository<ServicioAdicional> 
    implements ServicioAdicionalRepository {
    
    public ServicioAdicionalCsvRepository(String filePath) {
        super(filePath);
    }
    
    @Override
    protected void escribirEncabezado() throws IOException {
        // El encabezado se escribe en obtenerEncabezado()
    }
    
    @Override
    protected String obtenerEncabezado() {
        return "id,nombre,descripcion,precio,tipo";
    }
    
    @Override
    protected ServicioAdicional lineaAEntidad(String linea) {
        String[] campos = dividirLinea(linea);
        
        return new ServicioAdicional(
            campos[0], // id
            campos[1], // nombre
            campos[2], // descripcion
            Double.parseDouble(campos[3]), // precio
            TipoServicio.valueOf(campos[4]) // tipo
        );
    }
    
    @Override
    protected String entidadALinea(ServicioAdicional servicio) {
        return String.join(separator,
            escapar(servicio.getId()),
            escapar(servicio.getNombre()),
            escapar(servicio.getDescripcion()),
            String.valueOf(servicio.getPrecio()),
            servicio.getTipo().name()
        );
    }
    
    @Override
    protected String obtenerId(ServicioAdicional servicio) {
        return servicio.getId();
    }
    
    @Override
    public ServicioAdicional guardar(ServicioAdicional servicio) {
        return super.guardar(servicio);
    }
    
    @Override
    public Optional<ServicioAdicional> buscarPorId(String id) {
        return leerTodos().stream()
            .filter(s -> s.getId().equals(id))
            .findFirst();
    }
    
    @Override
    public List<ServicioAdicional> obtenerTodos() {
        return leerTodos();
    }
    
    @Override
    public ServicioAdicional actualizar(ServicioAdicional servicio) {
        return super.actualizar(servicio);
    }
    
    @Override
    public void eliminar(String id) {
        super.eliminar(id);
    }
}
