package Veterinaria;

// ANTIPATRÓN CORREGIDO: SPAGHETTI CODE
// Problema original en revisarAnimal(): 
// - Múltiples if-else innecesarios que todos retornaban lo mismo
// - Lógica confusa y redundante
// - Código difícil de mantener
//
// Solución: Se simplificó la lógica eliminando código redundante

public class Perro extends Animal {
    
    public Perro(String nombre, String colorPelaje, String comidaFavorita) {
        super(nombre, colorPelaje, comidaFavorita);
    }

    @Override
    public void tratarAnimal() {
        if (padecimiento == null) {
            System.out.println("El perro no presenta ningún padecimiento.");
            return;
        }

        switch (padecimiento) {
            case GRIPE:
                System.out.println("Tratando la gripe del perro con medicamentos y reposo.");
                break;
            case FRACTURA:
                System.out.println("Tratando la fractura del perro con inmovilización y cirugía si es necesario.");
                break;
            case INFECCION:
                System.out.println("Tratando la infección del perro con antibióticos.");
                break;
            default:
                System.out.println("Tratando el padecimiento del perro de manera general.");
                break;
        }
        
        this.padecimiento = null;
        System.out.println("El perro ha sido tratado exitosamente.\n");
    }
}
