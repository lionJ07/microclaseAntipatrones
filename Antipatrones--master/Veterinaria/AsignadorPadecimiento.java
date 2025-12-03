package Veterinaria;

import java.util.Random;

// NUEVA CLASE para aplicar Single Responsibility Principle
// Responsabilidad única: Asignar padecimientos aleatorios a los animales
// Esto antes estaba en la clase Animal (GOD OBJECT)

public class AsignadorPadecimiento {
    
    private static final Random random = new Random();

    public static Animal.Padecimiento asignarPadecimientoAleatorio() {
        Animal.Padecimiento[] valores = Animal.Padecimiento.values();
        return valores[random.nextInt(valores.length)];
    }

    public static void asignarPadecimientoA(Animal animal) {
        animal.setPadecimiento(asignarPadecimientoAleatorio());
    }
}