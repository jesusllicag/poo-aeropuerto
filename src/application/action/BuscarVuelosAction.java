package application.action;

import domain.contracts.Action;
import domain.model.Vuelo;
import domain.ports.inbound.GestionReservasUseCase;

import java.util.List;
import java.util.Scanner;

public class BuscarVuelosAction implements Action<Void> {
    
    private final Scanner scanner;
    private final GestionReservasUseCase gestionReservas;
    
    private String origen;
    private String destino;
    private List<Vuelo> vuelos;
    
    public BuscarVuelosAction(Scanner scanner, GestionReservasUseCase gestionReservas) {
        this.scanner = scanner;
        this.gestionReservas = gestionReservas;
    }
    
    @Override
    public void ingresarDatos() {
        System.out.println("\n--- BUSCAR VUELOS ---");
        
        System.out.print("Ciudad de origen: ");
        this.origen = scanner.nextLine().trim();
        
        System.out.print("Ciudad de destino: ");
        this.destino = scanner.nextLine().trim();
    }
    
    @Override
    public void ejecutar() {
        vuelos = gestionReservas.buscarVuelosDisponibles(origen, destino);
        
        if (vuelos.isEmpty()) {
            System.out.println("\n❌ No se encontraron vuelos para la ruta especificada.");
            System.out.println("Ruta buscada: " + origen + " → " + destino);
            return;
        }
        
        System.out.println("\n📋 VUELOS DISPONIBLES:");
        System.out.println("=".repeat(80));
        
        for (Vuelo vuelo : vuelos) {
            System.out.println("ID: " + vuelo.getId());
            System.out.println("Número de vuelo: " + vuelo.getNumeroVuelo());
            System.out.println("Ruta: " + vuelo.getOrigen() + " → " + vuelo.getDestino());
            System.out.println("Salida: " + vuelo.getFechaSalida());
            System.out.println("Llegada: " + vuelo.getFechaLlegada());
            System.out.println("Precio base: $" + String.format("%.2f", vuelo.getPrecioBase()));
            System.out.println("Asientos disponibles: " + vuelo.contarAsientosDisponibles());
            System.out.println("-".repeat(80));
        }
    }

    @Override
    public Void resultado() {
        return null;
    }   
}
