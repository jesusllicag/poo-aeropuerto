package infrastructure.csv;

import domain.model.Pasajero;
import domain.ports.outbound.PasajeroRepository;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

/**
 * Adaptador CSV para el repositorio de pasajeros
 */
public class PasajeroCsvRepository extends CsvRepository<Pasajero> implements PasajeroRepository {
    
    public PasajeroCsvRepository(String filePath) {
        super(filePath);
    }
    
    @Override
    protected void escribirEncabezado() throws IOException {
        // El encabezado se escribe en obtenerEncabezado()
    }
    
    @Override
    protected String obtenerEncabezado() {
        return "id,nombre,apellido,documento,email,telefono,millasAcumuladas,tipo";
    }
    
    @Override
    protected Pasajero lineaAEntidad(String linea) {
        String[] campos = dividirLinea(linea);
        
        Pasajero pasajero = new Pasajero(
            campos[0], // id
            campos[1], // nombre
            campos[2], // apellido
            campos[3], // documento
            campos[4], // email
            campos[5]  // telefono
        );
        
        // Acumular millas (esto actualizará el tipo automáticamente)
        double millas = Double.parseDouble(campos[6]);
        if (millas > 0) {
            pasajero.acumularMillas(millas);
        }
        
        return pasajero;
    }
    
    @Override
    protected String entidadALinea(Pasajero pasajero) {
        return String.join(separator,
            escapar(pasajero.getId()),
            escapar(pasajero.getNombre()),
            escapar(pasajero.getApellido()),
            escapar(pasajero.getDocumento()),
            escapar(pasajero.getEmail()),
            escapar(pasajero.getTelefono()),
            String.valueOf(pasajero.getMillasAcumuladas()),
            pasajero.getTipo().name()
        );
    }
    
    @Override
    protected String obtenerId(Pasajero pasajero) {
        return pasajero.getId();
    }
    
    @Override
    public Pasajero guardar(Pasajero pasajero) {
        return super.guardar(pasajero);
    }
    
    @Override
    public Optional<Pasajero> buscarPorId(String id) {
        return leerTodos().stream()
            .filter(p -> p.getId().equals(id))
            .findFirst();
    }
    
    @Override
    public Optional<Pasajero> buscarPorDocumento(String documento) {
        return leerTodos().stream()
            .filter(p -> p.getDocumento().equals(documento))
            .findFirst();
    }
    
    @Override
    public List<Pasajero> obtenerTodos() {
        return leerTodos();
    }
    
    @Override
    public Pasajero actualizar(Pasajero pasajero) {
        return super.actualizar(pasajero);
    }
    
    @Override
    public void eliminar(String id) {
        super.eliminar(id);
    }
}
