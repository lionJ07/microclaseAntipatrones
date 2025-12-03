package Veterinaria;

// ANTIPATRÓN CORREGIDO: COPY-PASTE PROGRAMMING
// Problema: En Perro y Gato se repetía la misma lógica de tratamiento
// con solo pequeñas diferencias en los mensajes.
//
// Solución: Crear una clase de servicio que centralice la lógica
// y use polimorfismo para las diferencias específicas

public class ServicioTratamiento {
    
    public static void tratarAnimal(Animal animal, String tipoAnimal) {
        if (animal.getPadecimiento() == null) {
            System.out.println("El " + tipoAnimal + " no presenta ningún padecimiento.");
            return;
        }

        Animal.Padecimiento padecimiento = animal.getPadecimiento();
        String mensaje = obtenerMensajeTratamiento(padecimiento, tipoAnimal);
        
        System.out.println(mensaje);
        animal.setPadecimiento(null);
        System.out.println("El " + tipoAnimal + " ha sido tratado exitosamente.\n");
    }

    private static String obtenerMensajeTratamiento(Animal.Padecimiento padecimiento, String tipoAnimal) {
        switch (padecimiento) {
            case GRIPE:
                return "Tratando la gripe del " + tipoAnimal + " con medicamentos y reposo.";
            case FRACTURA:
                return "Tratando la fractura del " + tipoAnimal + " con inmovilización y cirugía si es necesario.";
            case INFECCION:
                return "Tratando la infección del " + tipoAnimal + " con antibióticos.";
            default:
                return "Tratando el padecimiento del " + tipoAnimal + " de manera general.";
        }
    }
}