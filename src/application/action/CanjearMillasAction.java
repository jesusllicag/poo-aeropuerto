package application.action;

import domain.contracts.Action;
import domain.model.Pasajero;
import domain.ports.inbound.ProgramaMillasUseCase;

import java.util.Scanner;

public class CanjearMillasAction implements Action<Pasajero> {
    
    private final Scanner scanner;
    private final ProgramaMillasUseCase programaMillas;
    private Pasajero pasajero;
    
    private String reservaId;
    private double millas;
    private double descuento;
    
    public CanjearMillasAction(
        Scanner scanner, 
        ProgramaMillasUseCase programaMillas, 
        Pasajero pasajeroActual
    ) {
        this.scanner = scanner;
        this.programaMillas = programaMillas;
        this.pasajero = pasajeroActual;
    }
    
    @Override
    public void ingresarDatos() {
 
        System.out.println("\n--- CANJEAR MILLAS ---");
        System.out.println("Millas disponibles: " + String.format("%.0f", pasajero.getMillasAcumuladas()));
        System.out.println("(1 milla = $0.01)");
        
        System.out.print("\nID de la reserva: ");
        this.reservaId = scanner.nextLine();
        
        System.out.print("Cantidad de millas a canjear: ");
        this.millas = Double.parseDouble(scanner.nextLine());
    }
    
    @Override
    public void ejecutar() {
        descuento = programaMillas.canjearMillasPorDescuento(
            pasajero.getId(), 
            reservaId, 
            millas
        );
        
        // Actualizar referencia del pasajero
        pasajero = programaMillas.obtenerPasajero(pasajero.getId());
        
        System.out.println("\n✅ Millas canjeadas exitosamente!");
        System.out.println("Descuento aplicado: $" + String.format("%.2f", descuento));
        System.out.println("Millas restantes: " + String.format("%.0f", pasajero.getMillasAcumuladas()));
    }
    
    @Override
    public Pasajero resultado() {
        return pasajero;
    }
}
