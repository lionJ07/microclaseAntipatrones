package Veterinaria;

import java.util.ArrayList;
import java.util.List;

// ANTIPATRONES CORREGIDOS: 
// 1. ACOPLAMIENTO FUERTE
// 2. GOD OBJECT parcial

public class Veterinaria {
    private String nombre;
    private List<Animal> animales;

    public Veterinaria(String nombre) {
        this.nombre = nombre;
        this.animales = new ArrayList<>();
    }

    public void agregarAnimal(Animal animal) {
        animales.add(animal);
        System.out.println("Animal agregado: " + animal.getNombre());
    }

    public void mostrarAnimales() {
        System.out.println("\n=== Animales en " + nombre + " ===");
        if (animales.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }

        for (int i = 0; i < animales.size(); i++) {
            System.out.println("\n--- Animal #" + (i + 1) + " ---");
            System.out.println(animales.get(i).toString());
        }
        System.out.println();
    }

    public void tratarAnimales() {
        System.out.println("\n=== Tratando animales en " + nombre + " ===");
        if (animales.isEmpty()) {
            System.out.println("No hay animales para tratar.");
            return;
        }

        for (Animal animal : animales) {
            System.out.println("\nTratando a: " + animal.getNombre());
            animal.tratarAnimal();
        }
    }

    public String getNombre() {
        return nombre;
    }

    public List<Animal> getAnimales() {
        return new ArrayList<>(animales);
    }
}