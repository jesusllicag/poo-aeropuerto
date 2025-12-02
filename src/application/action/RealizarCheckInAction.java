package application.action;

import domain.contracts.Action;
import domain.ports.inbound.CheckInUseCase;

import java.util.Scanner;

public class RealizarCheckInAction implements Action<Void> {
    
    private final Scanner scanner;
    private final CheckInUseCase checkIn;
    
    private String reservaId;
    private boolean exito;
    
    public RealizarCheckInAction(Scanner scanner, CheckInUseCase checkIn) {
        this.scanner = scanner;
        this.checkIn = checkIn;
    }
    
    @Override
    public void ingresarDatos() {
        System.out.println("\n--- CHECK-IN EN LÍNEA ---");
        
        System.out.print("ID de la reserva: ");
        this.reservaId = scanner.nextLine();
    }
    
    @Override
    public void ejecutar() {
        if (checkIn.puedeRealizarCheckIn(reservaId)) {
            exito = checkIn.realizarCheckIn(reservaId);
            
            if (exito) {
                System.out.println("\n✅ CHECK-IN REALIZADO EXITOSAMENTE!");
                System.out.println("¡Buen viaje!");
            } else {
                System.out.println("\n❌ No se pudo realizar el check-in.");
            }
        } else {
            System.out.println("\n❌ No se puede realizar el check-in en este momento.");
            System.out.println("Verifique que:");
            System.out.println("- La reserva esté confirmada");
            System.out.println("- El check-in se hace entre 24 y 2 horas antes del vuelo");
            System.out.println("- No haya realizado ya el check-in");
        }
    }
    
    @Override
    public Void resultado() {
        return null;
    }
}
