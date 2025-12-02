package application.action;

import domain.contracts.Action;
import domain.ports.inbound.GestionReservasUseCase;

import java.util.Scanner;

public class CancelarReservaAction implements Action<Void> {
    
    private final Scanner scanner;
    private final GestionReservasUseCase gestionReservas;
    
    private String reservaId;
    private String confirmacion;
    
    public CancelarReservaAction(Scanner scanner, GestionReservasUseCase gestionReservas) {
        this.scanner = scanner;
        this.gestionReservas = gestionReservas;
    }
    
    @Override
    public void ingresarDatos() {
        System.out.println("\n--- CANCELAR RESERVA ---");
        
        System.out.print("ID de la reserva a cancelar: ");
        this.reservaId = scanner.nextLine();
        
        System.out.print("¿Está seguro de cancelar esta reserva? (S/N): ");
        this.confirmacion = scanner.nextLine();
    }
    
    @Override
    public void ejecutar() {
        if (confirmacion.equalsIgnoreCase("S")) {
            gestionReservas.cancelarReserva(reservaId);
            System.out.println("\n✅ Reserva cancelada exitosamente.");
        } else {
            System.out.println("\n❌ Cancelación abortada.");
        }
    }

    @Override
    public Void resultado() {
        return null;
    }
}
