import Veterinaria.*;

public class Main {
    public static void main(String[] args) {
        
        // ANTIPATRONES CORREGIDOS EN EL MAIN:
        // 1. ACOPLAMIENTO FUERTE
        // 2. GOD OBJECT
        
        // Crear veterinaria
        Veterinaria veterinaria = new Veterinaria("El Perro Feliz");
        
        // Crear animales
        Animal perro1 = new Perro("Firulais", "Café", "Croquetas");
        Animal perro2 = new Perro("Max", "Negro", "Pollo");
        Animal gato1 = new Gato("Michi", "Blanco", "Atún");
        
        // Asignar padecimientos aleatorios usando la clase especializada
        AsignadorPadecimiento.asignarPadecimientoA(perro1);
        AsignadorPadecimiento.asignarPadecimientoA(perro2);
        AsignadorPadecimiento.asignarPadecimientoA(gato1);
        
        // Agregar animales a la veterinaria
        veterinaria.agregarAnimal(perro1);
        veterinaria.agregarAnimal(perro2);
        veterinaria.agregarAnimal(gato1);
        
        // Mostrar estado inicial
        System.out.println("\n========== ESTADO INICIAL ==========");
        veterinaria.mostrarAnimales();
        
        // Tratar animales
        System.out.println("\n========== TRATAMIENTO ==========");
        veterinaria.tratarAnimales();
        
        // Mostrar estado final
        System.out.println("\n========== ESTADO FINAL ==========");
        veterinaria.mostrarAnimales();
        
    }
}