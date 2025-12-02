package infrastructure.config;

import application.ui.MainMenu;
import domain.ports.inbound.*;
import domain.ports.outbound.*;
import domain.services.*;
import infrastructure.csv.*;

/**
 * Configuración centralizada de dependencias (Wiring)
 * Implementa el patrón de inyección de dependencias manual
 */
public class DependencyInjection {
    
    private static final String DATA_DIR = "data/";
    
    // Repositorios
    private final VueloRepository vueloRepository;
    private final AsientoRepository asientoRepository;
    private final PasajeroRepository pasajeroRepository;
    private final ServicioAdicionalRepository servicioAdicionalRepository;
    private final ReservaRepository reservaRepository;
    
    // Casos de uso
    private final GestionReservasUseCase gestionReservasUseCase;
    private final CheckInUseCase checkInUseCase;
    private final ServiciosAdicionalesUseCase serviciosAdicionalesUseCase;
    private final ProgramaMillasUseCase programaMillasUseCase;

    // Utilidades
    private final MainMenu mainMenu;
    
    public DependencyInjection() {



        // Inicializar repositorios CSV
        this.asientoRepository = new AsientoCsvRepository(DATA_DIR + "asientos.csv");
        this.vueloRepository = new VueloCsvRepository(DATA_DIR + "vuelos.csv");
        
        // Inyectar dependencia de asientos en vuelos para cargar relación
        ((VueloCsvRepository) this.vueloRepository).setAsientoRepository(this.asientoRepository);
        
        this.pasajeroRepository = new PasajeroCsvRepository(DATA_DIR + "pasajeros.csv");
        this.servicioAdicionalRepository = new ServicioAdicionalCsvRepository(DATA_DIR + "servicios.csv");
        this.reservaRepository = new ReservaCsvRepository(DATA_DIR + "reservas.csv", (ServicioAdicionalCsvRepository) servicioAdicionalRepository);
        
        // Inicializar utilidades
        this.mainMenu = new MainMenu();

        // Inicializar servicios de dominio (casos de uso)
        this.gestionReservasUseCase = new GestionReservasService(
            reservaRepository,
            vueloRepository,
            asientoRepository,
            pasajeroRepository
        );
        
        this.checkInUseCase = new CheckInService(
            reservaRepository,
            vueloRepository
        );
        
        this.serviciosAdicionalesUseCase = new ServiciosAdicionalesService(
            servicioAdicionalRepository,
            reservaRepository
        );
        
        this.programaMillasUseCase = new ProgramaMillasService(
            pasajeroRepository,
            reservaRepository
        );
    }
    
    // Getters para los casos de uso
    public GestionReservasUseCase getGestionReservasUseCase() {
        return gestionReservasUseCase;
    }
    
    public CheckInUseCase getCheckInUseCase() {
        return checkInUseCase;
    }
    
    public ServiciosAdicionalesUseCase getServiciosAdicionalesUseCase() {
        return serviciosAdicionalesUseCase;
    }
    
    public ProgramaMillasUseCase getProgramaMillasUseCase() {
        return programaMillasUseCase;
    }
    
    // Getters para repositorios (útil para inicialización de datos)
    public VueloRepository getVueloRepository() {
        return vueloRepository;
    }
    
    public AsientoRepository getAsientoRepository() {
        return asientoRepository;
    }
    
    public PasajeroRepository getPasajeroRepository() {
        return pasajeroRepository;
    }
    
    public ServicioAdicionalRepository getServicioAdicionalRepository() {
        return servicioAdicionalRepository;
    }
    
    public ReservaRepository getReservaRepository() {
        return reservaRepository;
    }

    // Getter para utilidades
    public MainMenu getMainMenu() {
        return mainMenu;
    }
}
