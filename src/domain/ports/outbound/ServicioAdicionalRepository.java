package domain.ports.outbound;

import java.util.List;
import java.util.Optional;

import domain.model.ServicioAdicional;

/**
 * Puerto de salida para el repositorio de servicios adicionales
 */
public interface ServicioAdicionalRepository {
    
    /**
     * Guarda un servicio adicional
     * @param servicio Servicio adicional a guardar
     * @return Servicio adicional guardado
     */
    ServicioAdicional guardar(ServicioAdicional servicio);
    
    /**
     * Busca un servicio adicional por ID
     * @param id ID del servicio adicional
     * @return Optional con el servicio si existe
     */
    Optional<ServicioAdicional> buscarPorId(String id);
    
    /**
     * Obtiene todos los servicios adicionales
     * @return Lista de todos los servicios adicionales
     */
    List<ServicioAdicional> obtenerTodos();
    
    /**
     * Actualiza un servicio adicional existente
     * @param servicio Servicio con datos actualizados
     * @return Servicio actualizado
     */
    ServicioAdicional actualizar(ServicioAdicional servicio);
    
    /**
     * Elimina un servicio adicional
     * @param id ID del servicio a eliminar
     */
    void eliminar(String id);
}
