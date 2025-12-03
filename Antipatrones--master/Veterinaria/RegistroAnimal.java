package Veterinaria;

import java.util.Scanner;

// NUEVA CLASE para aplicar Single Responsibility Principle
// Responsabilidad única: Registrar animales mediante entrada del usuario
// Esto antes estaba mezclado en la clase Animal (GOD OBJECT)

public class RegistroAnimal {
    
    private Scanner scanner;

    public RegistroAnimal() {
        this.scanner = new Scanner(System.in);
    }

    public Perro registrarPerro() {
        System.out.println("\n=== Registro de Perro ===");
        System.out.print("Ingrese el nombre del perro: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Ingrese el color del pelaje: ");
        String colorPelaje = scanner.nextLine();
        
        System.out.print("Ingrese la comida favorita: ");
        String comidaFavorita = scanner.nextLine();

        return new Perro(nombre, colorPelaje, comidaFavorita);
    }

    public Gato registrarGato() {
        System.out.println("\n=== Registro de Gato ===");
        System.out.print("Ingrese el nombre del gato: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Ingrese el color del pelaje: ");
        String colorPelaje = scanner.nextLine();
        
        System.out.print("Ingrese la comida favorita: ");
        String comidaFavorita = scanner.nextLine();

        return new Gato(nombre, colorPelaje, comidaFavorita);
    }

    public void cerrarScanner() {
        if (scanner != null) {
            scanner.close();
        }
    }
}