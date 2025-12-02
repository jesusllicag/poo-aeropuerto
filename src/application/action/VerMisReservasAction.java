package application.action;

import domain.contracts.AuthenticatedAction;
import domain.model.ServicioAdicional;
import domain.model.Pasajero;
import domain.model.Reserva;
import domain.ports.inbound.GestionReservasUseCase;

import java.util.List;

public class VerMisReservasAction extends AuthenticatedAction<Void> {
    
    private final GestionReservasUseCase gestionReservas;
    private Pasajero pasajero;
    
    private List<Reserva> reservas;
    
    public VerMisReservasAction(GestionReservasUseCase gestionReservas) {
        this.gestionReservas = gestionReservas;
        
    }
    
    @Override
    public void ingresarDatos(Pasajero pasajero) {
        this.pasajero = pasajero;
    }
    
    @Override
    public void ejecutar() {
        reservas = gestionReservas.obtenerReservasPorPasajero(pasajero.getId());
        
        if (reservas.isEmpty()) {
            System.out.println("\n📭 No tiene reservas.");
            return;
        }
        
        System.out.println("\n📋 MIS RESERVAS:");
        System.out.println("=".repeat(80));
        
        for (Reserva reserva : reservas) {
            System.out.println("ID: " + reserva.getId());
            System.out.println("Vuelo: " + reserva.getVueloId());
            System.out.println("Asiento: " + reserva.getAsientoId());
            System.out.println("Estado: " + reserva.getEstado());
            System.out.println("Monto: $" + String.format("%.2f", reserva.getMontoTotal()));
            System.out.println("Check-in: " + (reserva.isCheckInRealizado() ? "✅ Realizado" : "❌ Pendiente"));
            System.out.println("Fecha: " + reserva.getFechaReserva());
            
            if (!reserva.getServiciosAdicionales().isEmpty()) {
                System.out.println("Servicios adicionales:");
                for (ServicioAdicional servicio : reserva.getServiciosAdicionales()) {
                    System.out.println("  - " + servicio.getNombre() + " ($" + servicio.getPrecio() + ")");
                }
            }
            
            System.out.println("-".repeat(80));
        }
    }
    
    @Override
    public Void resultado() {
        return null;
    }
}
