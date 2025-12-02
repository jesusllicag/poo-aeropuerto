package application.action;

import domain.contracts.Action;
import domain.model.ServicioAdicional;
import domain.ports.inbound.ServiciosAdicionalesUseCase;

import java.util.List;
import java.util.Scanner;

public class AgregarServiciosAction implements Action<Void> {
    
    private final Scanner scanner;
    private final ServiciosAdicionalesUseCase serviciosAdicionales;
    
    private String reservaId;
    private String servicioId;
    private List<ServicioAdicional> serviciosDisponibles;
    private boolean exito;
    
    public AgregarServiciosAction(Scanner scanner, ServiciosAdicionalesUseCase serviciosAdicionales) {
        this.scanner = scanner;
        this.serviciosAdicionales = serviciosAdicionales;
    }
    
    @Override
    public void ingresarDatos() {
        System.out.println("\n--- AGREGAR SERVICIOS ADICIONALES ---");
        
        System.out.print("ID de la reserva: ");
        this.reservaId = scanner.nextLine();
        
        // Mostrar servicios disponibles
        serviciosDisponibles = serviciosAdicionales.obtenerServiciosDisponibles();
        
        System.out.println("\n📋 SERVICIOS DISPONIBLES:");
        System.out.println("=".repeat(60));
        
        int index = 1;
        for (ServicioAdicional servicio : serviciosDisponibles) {
            System.out.println(index + ". " + servicio.getNombre());
            System.out.println("   " + servicio.getDescripcion());
            System.out.println("   Precio: $" + String.format("%.2f", servicio.getPrecio()));
            System.out.println("   ID: " + servicio.getId());
            System.out.println("-".repeat(60));
            index++;
        }
        
        System.out.print("\nID del servicio a agregar: ");
        this.servicioId = scanner.nextLine();
    }
    
    @Override
    public void ejecutar() {
        exito = serviciosAdicionales.agregarServicioAReserva(reservaId, servicioId);
        
        if (exito) {
            System.out.println("\n✅ Servicio agregado exitosamente a la reserva.");
        } else {
            System.out.println("\n❌ No se pudo agregar el servicio.");
        }
    }
    
    @Override
    public Void resultado() {
        return null;
    }
}
