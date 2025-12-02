package application.config;

import java.util.function.BooleanSupplier;
import domain.contracts.Action;

/**
 * Representa una opción del menú con su etiqueta, acción asociada y condición de visibilidad.
 * Permite configurar dinámicamente las opciones del menú principal.
 * 
 * @author Sistema de Gestión de Vuelos - UTP
 * @version 1.0
 */
public class MenuOption {
    
    private final int numero;
    private final String label;
    private final Action<?> action;
    private final BooleanSupplier condicion;
    
    /**
     * Constructor para opciones con condición
     * 
     * @param numero Número de la opción en el menú
     * @param label Texto descriptivo de la opción
     * @param actionSupplier Proveedor de la acción a ejecutar
     * @param condicion Condición que debe cumplirse para mostrar/ejecutar la opción
     */
    public MenuOption(int numero, String label, Action<?> action, BooleanSupplier condicion) {
        this.numero = numero;
        this.label = label;
        this.action = action;
        this.condicion = condicion;
    }
    
    /**
     * Constructor para opciones sin condición (siempre disponibles)
     * 
     * @param numero Número de la opción en el menú
     * @param label Texto descriptivo de la opción
     * @param action Acción a ejecutar
     */
    public MenuOption(int numero, String label, Action<?> action) {
        this(numero, label, action, () -> true);
    }
    
    /**
     * Verifica si la opción está disponible según su condición
     * 
     * @return true si la opción debe mostrarse, false en caso contrario
     */
    public boolean isDisponible() {
        return condicion.getAsBoolean();
    }
    
    /**
     * Crea una instancia de la acción asociada a esta opción
     * 
     * @return Nueva instancia de la acción
     */
    public Action<?> getAccion() {
        return action;
    }
    
    public int getNumero() {
        return numero;
    }
    
    public String getLabel() {
        return label;
    }
    
    /**
     * Formatea la opción para mostrarla en el menú
     * 
     * @return String formateado con el número y label
     */
    public String formatear() {
        return String.format("%-3d %s", numero, label);
    }
}
