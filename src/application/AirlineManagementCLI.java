package application;

import application.action.*;
import application.config.*;
import application.ui.*;
import domain.contracts.Action;
import domain.contracts.AuthenticatedAction;
import domain.model.Pasajero;
import domain.ports.inbound.*;
import infrastructure.config.DependencyInjection;

import java.util.Scanner;

/**
 * Controlador principal de la aplicación CLI para el sistema de gestión de vuelos.
 * Coordina el flujo de la aplicación, gestiona el menú principal y procesa las acciones del usuario.
 * 
 * Responsabilidades:
 * - Inicializar las dependencias del sistema
 * - Gestionar el ciclo de vida de la aplicación
 * - Coordinar la interacción entre el menú, las acciones y los casos de uso
 * - Mantener el estado de la sesión del usuario
 * 
 * @author Sistema de Gestión de Vuelos - UTP
 * @version 1.0
 */
public class AirlineManagementCLI {
    
    // Constantes
    private static final int OPCION_SALIR = 0;
    private static final Boolean LOG_DETAILS = false;
    
    // Componentes del sistema
    private final Scanner scanner;
    private final MainMenu menuMessages;
    private final MenuConfiguration menuConfig;
    
    // Casos de uso (inyectados)
    private final GestionReservasUseCase gestionReservas;
    private final CheckInUseCase checkIn;
    private final ServiciosAdicionalesUseCase serviciosAdicionales;
    private final ProgramaMillasUseCase programaMillas;
    private boolean continuar = true;

    // Estado de la aplicación
    private Pasajero pasajero;
    
    /**
     * Constructor que inicializa el CLI con todas sus dependencias.
     * 
     * @param di Contenedor de inyección de dependencias con todos los servicios configurados
     */
    public AirlineManagementCLI(DependencyInjection di) {
        this.scanner = new Scanner(System.in);
        this.menuMessages = di.getMainMenu();
        
        // Inyección de casos de uso
        this.gestionReservas = di.getGestionReservasUseCase();
        this.checkIn = di.getCheckInUseCase();
        this.serviciosAdicionales = di.getServiciosAdicionalesUseCase();
        this.programaMillas = di.getProgramaMillasUseCase();
        
        // Configuración del menú
        this.menuConfig = configurarMenu();
    }
    
    /**
     * Ciclo principal de la aplicación.
     * Muestra el menú, procesa las opciones del usuario y gestiona errores.
     */
    public void run() {
        menuMessages.mostrarTitulo();

        while (continuar) {
            try {
                menuMessages.mostrarMenuPrincipal(pasajero, menuConfig);
                int opcion = menuMessages.leerOpcionUsuario(scanner);
                
                if (esSalir(opcion)) {
                    continuar = false;
                    menuMessages.mostrarMensajeAgradecimiento();
                    continue;
                }
                
                Action<?> accion = menuConfig.ejecutarOpcion(opcion);
                procesarAccion(accion);

                menuMessages.esperarEnter(scanner);
                
            } catch (Exception e) {
                if (LOG_DETAILS) {
                    e.printStackTrace();
                }
                menuMessages.mostrarMensajeError(e.getMessage());
                menuMessages.esperarEnter(scanner);
            }
        }

        cerrarRecursos();
    }
    
    /**
     * Verifica si el usuario desea salir de la aplicación
     * 
     * @param opcion Opción ingresada
     * @return true si es la opción de salir, false en caso contrario
     */
    private boolean esSalir(int opcion) {
        return opcion == OPCION_SALIR;
    }
    
    /**
     * Cierra todos los recursos utilizados por la aplicación
     */
    private void cerrarRecursos() {
        if (scanner != null) {
            scanner.close();
        }
    }
    
    /**
     * Configura todas las opciones del menú con sus acciones y condiciones.
     * Separa las opciones públicas (sin autenticación) de las privadas (requieren sesión).
     * 
     * @return Configuración completa del menú
     */
    private MenuConfiguration configurarMenu() {
        MenuConfiguration config = new MenuConfiguration();
        
        registrarOpcionesPublicas(config);
        registrarOpcionesPrivadas(config);
        
        return config;
    }
    
    /**
     * Registra las opciones disponibles sin necesidad de autenticación
     * 
     * @param config Configuración del menú donde se registrarán las opciones
     */
    private void registrarOpcionesPublicas(MenuConfiguration config) {
        config.registrar(
            new MenuOption(
                1, 
                "Registrar nuevo pasajero",
                new RegistrarPasajeroAction(scanner, programaMillas),
                this::tieneSesionInactiva
            )
        );
                
        config.registrar(
            new MenuOption(
                2, 
                "Iniciar sesión",
                new IniciarSesionAction(scanner, gestionReservas, programaMillas),
                this::tieneSesionInactiva
            )
        );
                
        config.registrar(
            new MenuOption(
                3, 
                "Buscar vuelos disponibles",
                new BuscarVuelosAction(scanner, gestionReservas)
            )
        );
    }
    
    /**
     * Registra las opciones que requieren autenticación previa
     * 
     * @param config Configuración del menú donde se registrarán las opciones
     */
    private void registrarOpcionesPrivadas(MenuConfiguration config) {
        config.registrar(
            new MenuOption(
                4, 
                "Comprar boleto",
                new ComprarBoletoAction(scanner, gestionReservas, programaMillas),
                this::tieneSesionActiva
            )
        );
                
        config.registrar(
            new MenuOption(
                5, 
                "Ver mis reservas",
                new VerMisReservasAction(gestionReservas),
                this::tieneSesionActiva
            )
        );
                
        config.registrar(
            new MenuOption(
                6, 
                "Reasignar asiento",
                new ReasignarAsientoAction(scanner, gestionReservas),
                this::tieneSesionActiva
            )
        );
                
        config.registrar(
            new MenuOption(
                7, 
                "Cancelar reserva",
                new CancelarReservaAction(scanner, gestionReservas),
                this::tieneSesionActiva
            )
        );
                
        config.registrar(
            new MenuOption(
                8, 
                "Realizar check-in",
                new RealizarCheckInAction(scanner, checkIn),
                this::tieneSesionActiva
            )
        );
                
        config.registrar(
            new MenuOption(
                9, 
                "Agregar servicios adicionales",
                new AgregarServiciosAction(scanner, serviciosAdicionales),
                this::tieneSesionActiva
            )
        );
                
        config.registrar(
            new MenuOption(
                10, 
                "Canjear millas por descuento",
                new CanjearMillasAction(scanner, programaMillas, this.pasajeroActual()),
                this::tieneSesionActiva
            )
        );
                
        config.registrar(
            new MenuOption(
                11, 
                "Ver mi perfil",
                new VerPerfilAction(programaMillas, this.pasajeroActual()),
                this::tieneSesionActiva
            )
        );
    }
    
    /**
     * Verifica si existe una sesión activa de usuario
     * 
     * @return true si hay un pasajero autenticado, false en caso contrario
     */
    private boolean tieneSesionActiva() {
        return pasajero != null;
    }

    /**
     * Verifica si existe una sesión activa de usuario
     * 
     * @return true si hay un pasajero autenticado, false en caso contrario
     */
    private boolean tieneSesionInactiva() {
        return pasajero == null;
    }
    
    /**
     * Procesa una acción ejecutándola y actualizando el estado si es necesario.
     * Si la acción retorna un Pasajero, actualiza la sesión actual.
     * 
     * @param accion Acción a procesar
     */
    private void procesarAccion(Action<?> accion) {
        if (accion instanceof AuthenticatedAction) {
            ((AuthenticatedAction<?>) accion).ingresarDatos(this.pasajeroActual());
        } else {
            accion.ingresarDatos();
        }
        accion.ejecutar();
        
        Object resultado = accion.resultado();
        
        if (resultado instanceof Pasajero) {
            this.pasajero = (Pasajero) resultado;
        }
    }
    
    private Pasajero pasajeroActual() {
        return pasajero;
    }
}
