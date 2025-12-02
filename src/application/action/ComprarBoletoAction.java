package application.action;

import domain.contracts.AuthenticatedAction;
import domain.model.Pasajero;
import domain.model.Reserva;
import domain.ports.inbound.GestionReservasUseCase;
import domain.ports.inbound.ProgramaMillasUseCase;

import java.util.Scanner;

public class ComprarBoletoAction extends AuthenticatedAction<Pasajero> {
    
    private final Scanner scanner;
    private final GestionReservasUseCase gestionReservas;
    private final ProgramaMillasUseCase programaMillas;
    
    private String vueloId;
    private String clase;
    private Reserva reserva;
    private double millasGanadas;
    
    public ComprarBoletoAction(
        Scanner scanner, 
        GestionReservasUseCase gestionReservas,
        ProgramaMillasUseCase programaMillas
    ) {
        this.scanner = scanner;
        this.gestionReservas = gestionReservas;
        this.programaMillas = programaMillas;

    }
    
    @Override
    public void ingresarDatos(Pasajero pasajero) {
        this.pasajero = pasajero;
        
        System.out.println("\n--- COMPRAR BOLETO ---");
        
        System.out.print("ID del vuelo: ");
        this.vueloId = scanner.nextLine();
        
        System.out.println("\nClases disponibles:");
        System.out.println("1. ECONOMICA (+ $0.00)");
        System.out.println("2. EJECUTIVA (+ $150.00)");
        System.out.println("3. PRIMERA_CLASE (+ $350.00)");
        System.out.print("Seleccione clase: ");
        
        int opcionClase;
        try {
            String input = scanner.nextLine();
            opcionClase = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            opcionClase = -1;
        }
        
        switch (opcionClase) {
            case 1: this.clase = "ECONOMICA"; break;
            case 2: this.clase = "EJECUTIVA"; break;
            case 3: this.clase = "PRIMERA_CLASE"; break;
            default:
                throw new IllegalArgumentException("Clase no válida.");
        }
    }
    
    @Override
    public void ejecutar() {
        reserva = gestionReservas.comprarBoleto(pasajero.getId(), vueloId, clase);
        
        // Acumular millas
        millasGanadas = programaMillas.acumularMillas(
            pasajero.getId(), 
            reserva.getMontoTotal()
        );
        
        // Actualizar referencia del pasajero
        pasajero = programaMillas.obtenerPasajero(pasajero.getId());
        
        System.out.println("\n✅ BOLETO COMPRADO EXITOSAMENTE!");
        System.out.println("=".repeat(50));
        System.out.println("ID de Reserva: " + reserva.getId());
        System.out.println("Vuelo: " + reserva.getVueloId());
        System.out.println("Asiento: " + reserva.getAsientoId());
        System.out.println("Monto total: $" + String.format("%.2f", reserva.getMontoTotal()));
        if (reserva.getDescuentoAplicado() > 0) {
            System.out.println("Descuento aplicado: $" + String.format("%.2f", reserva.getDescuentoAplicado()));
        }
        System.out.println("Millas ganadas: " + String.format("%.0f", millasGanadas));
        System.out.println("=".repeat(50));
    }
    
    public Reserva getReserva() {
        return reserva;
    }
    
    @Override
    public Pasajero resultado() {
        return pasajero;
    }
}
