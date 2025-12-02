package application.action;

import domain.contracts.Action;
import domain.model.Pasajero;
import domain.ports.inbound.ProgramaMillasUseCase;

import java.util.Scanner;

public class RegistrarPasajeroAction implements Action<Pasajero> {
    
    private final Scanner scanner;
    private final ProgramaMillasUseCase programaMillas;
    
    private String nombre;
    private String apellido;
    private String documento;
    private String email;
    private String telefono;
    private Pasajero pasajero;
    
    public RegistrarPasajeroAction(Scanner scanner, ProgramaMillasUseCase programaMillas) {
        this.scanner = scanner;
        this.programaMillas = programaMillas;
    }
    
    @Override
    public void ingresarDatos() {
        System.out.println("\n--- REGISTRO DE NUEVO PASAJERO ---");
        
        System.out.print("Nombre: ");
        this.nombre = scanner.nextLine();
        
        System.out.print("Apellido: ");
        this.apellido = scanner.nextLine();
        
        System.out.print("Documento de identidad: ");
        this.documento = scanner.nextLine();
        
        System.out.print("Email: ");
        this.email = scanner.nextLine();
        
        System.out.print("Teléfono: ");
        this.telefono = scanner.nextLine();
    }
    
    @Override
    public void ejecutar() {
        this.pasajero = programaMillas.registrarPasajero(nombre, apellido, documento, email, telefono);
        
        System.out.println("\n✅ Pasajero registrado exitosamente!");
        System.out.println("ID: " + pasajero.getId());
        System.out.println("Documento: " + pasajero.getDocumento());
    }
    
    public Pasajero resultado() {
        return pasajero;
    }
}
