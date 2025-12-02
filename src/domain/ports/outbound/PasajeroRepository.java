package domain.ports.outbound;

import domain.model.Pasajero;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para el repositorio de pasajeros
 */
public interface PasajeroRepository {
    
    /**
     * Guarda un pasajero
     * @param pasajero Pasajero a guardar
     * @return Pasajero guardado
     */
    Pasajero guardar(Pasajero pasajero);
    
    /**
     * Busca un pasajero por ID
     * @param id ID del pasajero
     * @return Optional con el pasajero si existe
     */
    Optional<Pasajero> buscarPorId(String id);
    
    /**
     * Busca un pasajero por documento
     * @param documento Documento del pasajero
     * @return Optional con el pasajero si existe
     */
    Optional<Pasajero> buscarPorDocumento(String documento);
    
    /**
     * Obtiene todos los pasajeros
     * @return Lista de todos los pasajeros
     */
    List<Pasajero> obtenerTodos();
    
    /**
     * Actualiza un pasajero existente
     * @param pasajero Pasajero con datos actualizados
     * @return Pasajero actualizado
     */
    Pasajero actualizar(Pasajero pasajero);
    
    /**
     * Elimina un pasajero
     * @param id ID del pasajero a eliminar
     */
    void eliminar(String id);
}
