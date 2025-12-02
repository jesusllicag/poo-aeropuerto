package infrastructure.bootstrap;

import application.AirlineManagementCLI;
import infrastructure.config.*;

public class App {
    
    public static void main(String[] args) {

        // Inicializar dependencias
        DependencyInjection di = new DependencyInjection();
        
        // Inicializar datos de ejemplo
        DataInitializer initializer = new DataInitializer(di);
        initializer.inicializarDatos();
        
        // Iniciar aplicación CLI
        AirlineManagementCLI cli = new AirlineManagementCLI(di);
        cli.run();
    }
}
