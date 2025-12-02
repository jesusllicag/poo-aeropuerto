package domain.contracts;

import java.util.Scanner;
import application.config.MenuConfiguration;
import domain.model.Pasajero;

/**
 * Contrato para la interfaz del menú principal del sistema de gestión de vuelos.
 * Define las operaciones básicas de visualización e interacción con el usuario
 * en la interfaz de línea de comandos (CLI).
 * 
 * Esta interfaz separa la lógica de presentación de la lógica de negocio,
 * permitiendo diferentes implementaciones de UI sin afectar el dominio.
 * 
 * @author Sistema de Gestión de Vuelos - AIRLINE
 * @version 1.0
 */
public interface MainMenuInterface {
    
    /**
     * Muestra el título y banner principal del sistema.
     * Incluye información de bienvenida y branding de la aplicación.
     */
    public void mostrarTitulo();
    
    /**
     * Muestra el menú principal con todas las opciones disponibles según la configuración.
     * Si hay un pasajero autenticado, muestra su información (nombre, tipo, millas).
     * Las opciones se muestran dinámicamente basándose en sus condiciones de disponibilidad.
     * 
     * @param pasajero El pasajero actualmente autenticado en el sistema,
     *                 o null si no hay sesión activa
     * @param menuConfig Configuración del menú con todas las opciones y sus condiciones
     */
    public void mostrarMenuPrincipal(Pasajero pasajero, MenuConfiguration menuConfig);
    
    /**
     * Muestra un mensaje indicando al usuario que debe iniciar sesión
     * para acceder a funcionalidades que requieren autenticación.
     */
    public void mostrarMensajeIniciarSesion();
    
    /**
     * Espera a que el usuario presione ENTER para continuar.
     * Útil para pausar la ejecución después de mostrar información
     * y permitir al usuario leer los mensajes antes de continuar.
     * 
     * @param scanner El objeto Scanner para leer la entrada del usuario
     */
    public void esperarEnter(Scanner scanner);
    
    /**
     * Lee y valida la opción ingresada por el usuario desde la consola.
     * Maneja errores de formato y retorna -1 si la entrada no es válida.
     * 
     * @param scanner El objeto Scanner para leer la entrada del usuario
     * @return El número de opción seleccionada, o -1 si la entrada es inválida
     */
    public int leerOpcionUsuario(Scanner scanner);

    /**
     * Muestra un mensaje de agradecimiento al usuario al salir del sistema.
     */
    public void mostrarMensajeAgradecimiento();

    /**
     * Muestra un mensaje de error con el texto proporcionado.
     * 
     * @param mensaje El mensaje de error a mostrar
     */    
    public void mostrarMensajeError(String mensaje);
}