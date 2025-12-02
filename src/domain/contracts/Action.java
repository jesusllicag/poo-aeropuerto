package domain.contracts;

/**
 * Interfaz que define la estructura para todas las acciones de la aplicacion.
 * Cada acción se divide en tres fases:
 * 1. ingresarDatos(): Captura los datos necesarios desde la consola
 * 2. ejecutar(): Ejecuta la lógica de negocio llamando al caso de uso correspondiente
 * 3. devolverResultado(): Retorna el resultado del caso de uso, si aplica
 */
public interface Action<R> {
    
    /**
     * Solicita y captura los datos necesarios desde la consola
     */
    void ingresarDatos();
    
    /**
     * Ejecuta la acción utilizando los casos de uso correspondientes
     */
    void ejecutar();
    
    /**
     * Devuelve el resultado del caso de uso, si aplica
     */
    R resultado();
}
