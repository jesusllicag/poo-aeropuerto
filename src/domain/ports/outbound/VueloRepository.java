package domain.ports.outbound;

import domain.model.Vuelo;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para el repositorio de vuelos
 */
public interface VueloRepository {
    
    /**
     * Guarda un vuelo
     * @param vuelo Vuelo a guardar
     * @return Vuelo guardado
     */
    Vuelo guardar(Vuelo vuelo);
    
    /**
     * Busca un vuelo por ID
     * @param id ID del vuelo
     * @return Optional con el vuelo si existe
     */
    Optional<Vuelo> buscarPorId(String id);
    
    /**
     * Obtiene todos los vuelos
     * @return Lista de todos los vuelos
     */
    List<Vuelo> obtenerTodos();
    
    /**
     * Busca vuelos por origen y destino
     * @param origen Ciudad de origen
     * @param destino Ciudad de destino
     * @return Lista de vuelos que coinciden
     */
    List<Vuelo> buscarPorOrigenYDestino(String origen, String destino);
    
    /**
     * Elimina un vuelo
     * @param id ID del vuelo a eliminar
     */
    void eliminar(String id);
    
    /**
     * Actualiza un vuelo existente
     * @param vuelo Vuelo con datos actualizados
     * @return Vuelo actualizado
     */
    Vuelo actualizar(Vuelo vuelo);
}
