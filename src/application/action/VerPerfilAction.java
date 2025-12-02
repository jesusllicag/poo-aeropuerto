package application.action;

import domain.contracts.AuthenticatedAction;
import domain.model.Pasajero;
import domain.ports.inbound.ProgramaMillasUseCase;

public class VerPerfilAction extends AuthenticatedAction<Pasajero> {
    
    private final ProgramaMillasUseCase programaMillas;
    private Pasajero pasajero;
    
    public VerPerfilAction(ProgramaMillasUseCase programaMillas, Pasajero pasajero) {
        this.programaMillas = programaMillas;
        
    }
    
    @Override
    public void ingresarDatos(Pasajero pasajero) {
        this.pasajero = pasajero;
    }
    
    @Override
    public void ejecutar() {
        // Actualizar información del pasajero
        pasajero = programaMillas.obtenerPasajero(pasajero.getId());
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("MI PERFIL");
        System.out.println("=".repeat(50));
        System.out.println("Nombre: " + pasajero.getNombreCompleto());
        System.out.println("Documento: " + pasajero.getDocumento());
        System.out.println("Email: " + pasajero.getEmail());
        System.out.println("Teléfono: " + pasajero.getTelefono());
        System.out.println("Tipo de pasajero: " + pasajero.getTipo());
        System.out.println("Millas acumuladas: " + String.format("%.0f", pasajero.getMillasAcumuladas()));
        System.out.println("Descuento por tipo: " + String.format("%.0f%%", pasajero.calcularDescuentoPorTipo() * 100));
        System.out.println("=".repeat(50));
    }
    
    @Override
    public Pasajero resultado() {
        return pasajero;
    }
}
