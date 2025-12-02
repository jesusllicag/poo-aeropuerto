package domain.ports.outbound;

import java.util.List;
import java.util.Optional;

import domain.model.Asiento;

/**
 * Puerto de salida para el repositorio de asientos
 */
public interface AsientoRepository {
    
    /**
     * Guarda un asiento
     * @param asiento Asiento a guardar
     * @return Asiento guardado
     */
    Asiento guardar(Asiento asiento);
    
    /**
     * Busca un asiento por ID
     * @param id ID del asiento
     * @return Optional con el asiento si existe
     */
    Optional<Asiento> buscarPorId(String id);
    
    /**
     * Obtiene todos los asientos
     * @return Lista de todos los asientos
     */
    List<Asiento> obtenerTodos();
    
    /**
     * Busca asientos por vuelo
     * @param vueloId ID del vuelo
     * @return Lista de asientos del vuelo
     */
    List<Asiento> buscarPorVuelo(String vueloId);
    
    /**
     * Busca asientos disponibles por vuelo
     * @param vueloId ID del vuelo
     * @return Lista de asientos disponibles
     */
    List<Asiento> buscarDisponiblesPorVuelo(String vueloId);
    
    /**
     * Actualiza un asiento existente
     * @param asiento Asiento con datos actualizados
     * @return Asiento actualizado
     */
    Asiento actualizar(Asiento asiento);
    
    /**
     * Elimina un asiento
     * @param id ID del asiento a eliminar
     */
    void eliminar(String id);
}
