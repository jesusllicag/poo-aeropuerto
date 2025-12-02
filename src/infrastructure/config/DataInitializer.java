package infrastructure.config;

import domain.model.ServicioAdicional;
import domain.model.Asiento;
import domain.model.Pasajero;
import domain.model.Vuelo;
import domain.ports.outbound.*;
import domain.utils.enums.ClaseAsiento;
import domain.utils.enums.TipoServicio;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Inicializador de datos de ejemplo para el sistema
 */
public class DataInitializer {
    
    private final VueloRepository vueloRepository;
    private final AsientoRepository asientoRepository;
    private final PasajeroRepository pasajeroRepository;
    private final ServicioAdicionalRepository servicioRepository;
    
    public DataInitializer(DependencyInjection di) {
        this.vueloRepository = di.getVueloRepository();
        this.asientoRepository = di.getAsientoRepository();
        this.pasajeroRepository = di.getPasajeroRepository();
        this.servicioRepository = di.getServicioAdicionalRepository();
    }
    
    /**
     * Inicializa datos de ejemplo si no existen
     */
    public void inicializarDatos() {
        if (!vueloRepository.obtenerTodos().isEmpty()) {
            return; // Ya hay datos
        }
        
        System.out.println("Inicializando datos de ejemplo...");
        
        inicializarVuelos();
        inicializarPasajeros();
        inicializarServicios();
        
        System.out.println("Datos de ejemplo inicializados correctamente.");
    }
    
    private void inicializarVuelos() {
        LocalDateTime ahora = LocalDateTime.now();
        
        // Vuelo 1: Lima - Buenos Aires
        String vuelo1Id = UUID.randomUUID().toString();
        Vuelo vuelo1 = new Vuelo(
            vuelo1Id,
            "LA100",
            "Lima",
            "Buenos Aires",
            ahora.plusDays(5),
            ahora.plusDays(5).plusHours(4),
            60,
            350.00
        );
        vueloRepository.guardar(vuelo1);
        crearAsientosParaVuelo(vuelo1Id, 60);
        
        // Vuelo 2: Lima - Ciudad de México
        String vuelo2Id = UUID.randomUUID().toString();
        Vuelo vuelo2 = new Vuelo(
            vuelo2Id,
            "LA200",
            "Lima",
            "Ciudad de México",
            ahora.plusDays(3),
            ahora.plusDays(3).plusHours(5),
            80,
            420.00
        );
        vueloRepository.guardar(vuelo2);
        crearAsientosParaVuelo(vuelo2Id, 80);
        
        // Vuelo 3: Lima - Bogotá
        String vuelo3Id = UUID.randomUUID().toString();
        Vuelo vuelo3 = new Vuelo(
            vuelo3Id,
            "LA300",
            "Lima",
            "Bogotá",
            ahora.plusDays(2),
            ahora.plusDays(2).plusHours(2),
            50,
            280.00
        );
        vueloRepository.guardar(vuelo3);
        crearAsientosParaVuelo(vuelo3Id, 50);
        
        // Vuelo 4: Buenos Aires - Lima
        String vuelo4Id = UUID.randomUUID().toString();
        Vuelo vuelo4 = new Vuelo(
            vuelo4Id,
            "LA101",
            "Buenos Aires",
            "Lima",
            ahora.plusDays(7),
            ahora.plusDays(7).plusHours(4),
            60,
            350.00
        );
        vueloRepository.guardar(vuelo4);
        crearAsientosParaVuelo(vuelo4Id, 60);
    }
    
    private void crearAsientosParaVuelo(String vueloId, int capacidad) {
        int asientosEconomica = (int) (capacidad * 0.70); // 70% económica
        int asientosEjecutiva = (int) (capacidad * 0.20); // 20% ejecutiva
        int asientosPrimera = capacidad - asientosEconomica - asientosEjecutiva; // resto primera clase
        
        int numero = 1;
        
        // Crear asientos de Primera Clase
        for (int i = 0; i < asientosPrimera; i++) {
            Asiento asiento = new Asiento(
                UUID.randomUUID().toString(),
                vueloId,
                String.format("%dA", numero++),
                ClaseAsiento.PRIMERA_CLASE,
                ClaseAsiento.PRIMERA_CLASE.getPrecioAdicional()
            );
            asientoRepository.guardar(asiento);
        }
        
        // Crear asientos Ejecutivos
        for (int i = 0; i < asientosEjecutiva; i++) {
            Asiento asiento = new Asiento(
                UUID.randomUUID().toString(),
                vueloId,
                String.format("%dB", numero++),
                ClaseAsiento.EJECUTIVA,
                ClaseAsiento.EJECUTIVA.getPrecioAdicional()
            );
            asientoRepository.guardar(asiento);
        }
        
        // Crear asientos Económicos
        for (int i = 0; i < asientosEconomica; i++) {
            Asiento asiento = new Asiento(
                UUID.randomUUID().toString(),
                vueloId,
                String.format("%dC", numero++),
                ClaseAsiento.ECONOMICA,
                ClaseAsiento.ECONOMICA.getPrecioAdicional()
            );
            asientoRepository.guardar(asiento);
        }
    }
    
    private void inicializarPasajeros() {
        Pasajero p1 = new Pasajero(
            UUID.randomUUID().toString(),
            "Juan",
            "Pérez",
            "12345678",
            "juan.perez@email.com",
            "+51987654321"
        );
        pasajeroRepository.guardar(p1);
        
        Pasajero p2 = new Pasajero(
            UUID.randomUUID().toString(),
            "María",
            "García",
            "87654321",
            "maria.garcia@email.com",
            "+51912345678"
        );
        pasajeroRepository.guardar(p2);
        
        Pasajero p3 = new Pasajero(
            UUID.randomUUID().toString(),
            "Carlos",
            "López",
            "11223344",
            "carlos.lopez@email.com",
            "+51998877665"
        );
        pasajeroRepository.guardar(p3);
    }
    
    private void inicializarServicios() {
        servicioRepository.guardar(new ServicioAdicional(
            UUID.randomUUID().toString(),
            "Equipaje Extra 23kg",
            "Maleta adicional de hasta 23 kilogramos",
            45.00,
            TipoServicio.EQUIPAJE_EXTRA
        ));
        
        servicioRepository.guardar(new ServicioAdicional(
            UUID.randomUUID().toString(),
            "Comida Premium",
            "Menú gourmet durante el vuelo",
            25.00,
            TipoServicio.COMIDA
        ));
        
        servicioRepository.guardar(new ServicioAdicional(
            UUID.randomUUID().toString(),
            "WiFi a Bordo",
            "Acceso ilimitado a internet durante el vuelo",
            15.00,
            TipoServicio.WIFI
        ));
        
        servicioRepository.guardar(new ServicioAdicional(
            UUID.randomUUID().toString(),
            "Entretenimiento Premium",
            "Acceso a películas y series premium",
            10.00,
            TipoServicio.ENTRETENIMIENTO
        ));
        
        servicioRepository.guardar(new ServicioAdicional(
            UUID.randomUUID().toString(),
            "Prioridad de Abordaje",
            "Abordaje prioritario antes del grupo general",
            20.00,
            TipoServicio.PRIORIDAD_ABORDAJE
        ));
        
        servicioRepository.guardar(new ServicioAdicional(
            UUID.randomUUID().toString(),
            "Bebidas Premium",
            "Selección de bebidas alcohólicas y premium",
            18.00,
            TipoServicio.BEBIDA
        ));
    }
}
