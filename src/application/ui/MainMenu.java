package application.ui;

import java.util.Scanner;

import application.config.MenuConfiguration;
import application.config.MenuOption;
import domain.contracts.MainMenuInterface;
import domain.model.Pasajero;

public class MainMenu implements MainMenuInterface {

    @Override
    public void mostrarTitulo() {
        System.out.println("==============================================");
        System.out.println("     SISTEMA DE GESTIÓN DE VUELOS - UTP");
        System.out.println("==============================================\n");
    }

    @Override
    public void mostrarMenuPrincipal(Pasajero pasajero, MenuConfiguration menuConfig) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("MENÚ PRINCIPAL");
        System.out.println("=".repeat(50));
        
        if (pasajero != null) {
            System.out.println("👤 Usuario: " + pasajero.getNombreCompleto());
            System.out.println("✈️  Tipo: " + pasajero.getTipo());
            System.out.println("🎯 Millas: " + String.format("%.0f", pasajero.getMillasAcumuladas()));
            System.out.println("-".repeat(50));
        }
        
        // Mostrar opciones disponibles dinámicamente
        for (MenuOption option : menuConfig.getOpcionesDisponibles()) {
            System.out.println(option.formatear());
        }
        
        System.out.println("0.  Salir");
        System.out.println("=".repeat(50));
        System.out.print("Seleccione una opción: ");
    }

    @Override
    public void mostrarMensajeIniciarSesion() {
        System.out.println("\n❌ Debe iniciar sesión primero (opción 2).");
    }

    @Override
    public void esperarEnter(Scanner scanner) {
        System.out.print("\nPresione ENTER para continuar...");
        scanner.nextLine();
    }
    
    @Override
    public int leerOpcionUsuario(Scanner scanner) {
        try {
            String input = scanner.nextLine();
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    @Override
    public void mostrarMensajeAgradecimiento() {
        System.out.println("\n¡Gracias por usar nuestro sistema! ¡Buen viaje!");
    }

    @Override
    public void mostrarMensajeError(String mensaje) {
        System.out.println("\n❌ Error: " + mensaje);
    }
}
