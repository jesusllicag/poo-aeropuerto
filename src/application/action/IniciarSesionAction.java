package application.action;

import domain.contracts.Action;
import domain.model.Pasajero;
import domain.model.Reserva;
import domain.ports.inbound.GestionReservasUseCase;
import domain.ports.inbound.ProgramaMillasUseCase;

import java.util.List;
import java.util.Scanner;

public class IniciarSesionAction implements Action<Pasajero> {
    
    private final Scanner scanner;
    private final GestionReservasUseCase gestionReservas;
    private final ProgramaMillasUseCase programaMillas;
    
    private String documento;
    private String id;
    private Pasajero pasajero;
    
    public IniciarSesionAction(
        Scanner scanner, 
        GestionReservasUseCase gestionReservas, 
        ProgramaMillasUseCase programaMillas
    ) {
        this.scanner = scanner;
        this.gestionReservas = gestionReservas;
        this.programaMillas = programaMillas;
    }
    
    @Override
    public void ingresarDatos() {
        System.out.println("\n--- INICIAR SESIÓN ---");
        System.out.print("Ingrese su documento de identidad: ");
        this.documento = scanner.nextLine();
    }
    
    @Override
    public void ejecutar() {
        try {
            // Buscar pasajero por documento
            List<Reserva> reservas = gestionReservas.obtenerReservasPorPasajero(documento);
            
            if (!reservas.isEmpty()) {
                pasajero = programaMillas.obtenerPasajero(reservas.get(0).getPasajeroId());
                System.out.println("\n✅ Sesión iniciada: Bienvenido " + pasajero.getNombreCompleto());
            } else {
                // Intentar buscar directamente
                System.out.print("Ingrese su ID de pasajero: ");
                this.id = scanner.nextLine();
                pasajero = programaMillas.obtenerPasajero(id);
                System.out.println("\n✅ Sesión iniciada: Bienvenido " + pasajero.getNombreCompleto());
            }
        } catch (Exception e) {
            System.out.println("\n❌ Pasajero no encontrado. Por favor, regístrese primero.");
        }
    }
    
    @Override
    public Pasajero resultado() {
        return pasajero;
    }
}
