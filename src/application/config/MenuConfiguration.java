package application.config;

import java.util.*;
import java.util.stream.Collectors;

import domain.contracts.Action;

/**
 * Configurador y gestor de las opciones del menú principal.
 * Mantiene el registro de todas las opciones disponibles y permite
 * su consulta dinámica basada en condiciones.
 * 
 * @author Sistema de Gestión de Vuelos - UTP
 * @version 1.0
 */
public class MenuConfiguration {
    
    private final Map<Integer, MenuOption> opciones;
    
    public MenuConfiguration() {
        this.opciones = new LinkedHashMap<>();
    }
    
    /**
     * Registra una nueva opción en la configuración del menú
     * 
     * @param option Opción a registrar
     * @return Esta instancia para permitir encadenamiento de métodos
     */
    public MenuConfiguration registrar(MenuOption option) {
        opciones.put(option.getNumero(), option);
        return this;
    }
    
    /**
     * Obtiene todas las opciones disponibles según sus condiciones
     * 
     * @return Lista de opciones que cumplen sus condiciones
     */
    public List<MenuOption> getOpcionesDisponibles() {
        return opciones.values().stream()
                .filter(MenuOption::isDisponible)
                .collect(Collectors.toList());
    }
    
    /**
     * Obtiene todas las opciones registradas (sin filtrar por condición)
     * 
     * @return Lista de todas las opciones
     */
    public List<MenuOption> getTodasLasOpciones() {
        return new ArrayList<>(opciones.values());
    }
    
    /**
     * Busca una opción por su número
     * 
     * @param numero Número de la opción
     * @return Optional con la opción si existe
     */
    public Optional<MenuOption> getOpcion(int numero) {
        return Optional.ofNullable(opciones.get(numero));
    }
    
    /**
     * Ejecuta la acción asociada a un número de opción
     * 
     * @param numero Número de la opción a ejecutar
     * @return La acción creada, si existe la opción
     * @throws IllegalArgumentException si la opción no existe o no está disponible
     */
    public Action<?> ejecutarOpcion(int numero) {
        MenuOption option = opciones.get(numero);
        
        if (option == null) {
            throw new IllegalArgumentException("Opción no válida: " + numero);
        }
        
        if (!option.isDisponible()) {
            throw new IllegalStateException("Opción no disponible en este momento: " + numero);
        }
        
        return option.getAccion();
    }
    
    /**
     * Verifica si existe una opción con el número dado
     * 
     * @param numero Número de la opción
     * @return true si existe, false en caso contrario
     */
    public boolean existeOpcion(int numero) {
        return opciones.containsKey(numero);
    }
}
