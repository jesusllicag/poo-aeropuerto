package application.action;

import domain.contracts.AuthenticatedAction;
import domain.model.Pasajero;
import domain.model.Reserva;
import domain.ports.inbound.GestionReservasUseCase;

import java.util.Scanner;

public class ReasignarAsientoAction extends AuthenticatedAction<Void> {
    
    private final Scanner scanner;
    private final GestionReservasUseCase gestionReservas;
    
    private String reservaId;
    private String nuevoAsientoId;
    private Reserva reserva;
    
    public ReasignarAsientoAction(Scanner scanner, GestionReservasUseCase gestionReservas) {
        this.scanner = scanner;
        this.gestionReservas = gestionReservas;
    }
    
    @Override
    public void ingresarDatos(Pasajero pasajero) {
        System.out.println("\n--- REASIGNAR ASIENTO ---");
        
        System.out.print("ID de la reserva: ");
        this.reservaId = scanner.nextLine();
        
        System.out.print("ID del nuevo asiento: ");
        this.nuevoAsientoId = scanner.nextLine();
    }
    
    @Override
    public void ejecutar() {
        reserva = gestionReservas.reasignarAsiento(reservaId, nuevoAsientoId);
        
        System.out.println("\n✅ Asiento reasignado exitosamente!");
        System.out.println("Nuevo asiento: " + reserva.getAsientoId());
        System.out.println("Nuevo monto: $" + String.format("%.2f", reserva.getMontoTotal()));
    }

    @Override
    public Void resultado() {
        return null;
    }
}
