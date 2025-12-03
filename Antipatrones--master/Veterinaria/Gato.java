package Veterinaria;

// ANTIPATRÓN EVITADO: COPY-PASTE PROGRAMMING
// En lugar de copiar el código de Perro y cambiar solo los mensajes,
// se reutiliza la estructura y se personaliza solo lo necesario

public class Gato extends Animal {
    
    public Gato(String nombre, String colorPelaje, String comidaFavorita) {
        super(nombre, colorPelaje, comidaFavorita);
    }

    @Override
    public void tratarAnimal() {
        if (padecimiento == null) {
            System.out.println("El gato no presenta ningún padecimiento.");
            return;
        }

        switch (padecimiento) {
            case GRIPE:
                System.out.println("Tratando la gripe del gato con medicamentos específicos para felinos.");
                break;
            case FRACTURA:
                System.out.println("Tratando la fractura del gato con inmovilización suave y cuidado especial.");
                break;
            case INFECCION:
                System.out.println("Tratando la infección del gato con antibióticos para felinos.");
                break;
            default:
                System.out.println("Tratando el padecimiento del gato de manera general.");
                break;
        }
        
        this.padecimiento = null;
        System.out.println("El gato ha sido tratado exitosamente.\n");
    }
}